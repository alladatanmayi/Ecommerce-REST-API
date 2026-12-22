package com.group.rest_demo.service;

import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.group.rest_demo.model.Customer;
import com.group.rest_demo.repository.CustomerRepository;
import com.group.rest_demo.exception.CustomerNotFoundException;
import com.group.rest_demo.exception.DuplicateEmailException;
import java.time.LocalDateTime;


@Service
public class CustomerService {

    @Autowired
    private CustomerRepository repository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    	
    @Autowired
    private EmailService emailService;

    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    public Customer getCustomerById(int id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new CustomerNotFoundException(
                        "Customer with ID " + id + " not found"
                    )
                );
    }

    public Customer createCustomer(Customer customer) {

        // Checking if email is already registered
        if (repository.existsByEmail(customer.getEmail())) {

            throw new DuplicateEmailException(
                "Email already registered: " + customer.getEmail()
            );
        }


        // Current timestamp
        LocalDateTime now = LocalDateTime.now();


        // Generating a random 6-digit OTP
        String otp = String.valueOf(
            100000 + new Random().nextInt(900000)
        );


        // Set initial account information
        customer.setAccountStatus("active");

        customer.setEmailVerified(false);

        customer.setOtp(otp);

        customer.setOtpSentAt(now);

        customer.setCreatedAt(now);

        customer.setUpdatedAt(now);

        customer.setPasswordHash(null);
        
        // Saving customer to database
        Customer savedCustomer = repository.save(customer);


        // Sending OTP email
        emailService.sendOtpEmail(
            savedCustomer.getEmail(),
            savedCustomer.getFirstName(),
            otp
        );


        return savedCustomer;
    }
    
    public Customer verifyOtp(int customerId, String enteredOtp) {

        // Finding the customer
        Customer customer = repository.findById(customerId)
                .orElseThrow(() ->
                    new CustomerNotFoundException(
                        "Customer with ID " + customerId + " not found"
                    )
                );


        // Checking if email is already verified
        if (customer.isEmailVerified()) {

            return customer;
        }


        // Checking if OTP exists
        if (customer.getOtp() == null) {

            throw new RuntimeException(
                "No OTP found. Please request a new OTP."
            );
        }


        // Checking OTP
        if (!customer.getOtp().equals(enteredOtp)) {

            throw new RuntimeException(
                "Invalid OTP."
            );
        }


        // Checking OTP expiry
        LocalDateTime now = LocalDateTime.now();

        if (customer.getOtpSentAt() == null ||
            customer.getOtpSentAt().plusMinutes(5).isBefore(now)) {

            throw new RuntimeException(
                "OTP has expired. Please request a new OTP."
            );
        }


        // OTP is correct
        customer.setEmailVerified(true);

        customer.setEmailVerifiedAt(now);

        customer.setOtp(null);

        customer.setOtpSentAt(null);

        customer.setUpdatedAt(now);


        // Saving changes
        Customer savedCustomer = repository.save(customer);


        // Now that email is verified,
        // sending the welcome email

        emailService.sendSignupEmail(
            savedCustomer.getEmail(),
            savedCustomer.getFirstName()
        );


        // Storing timestamp of welcome email
        savedCustomer.setSignupEmailSentAt(
            LocalDateTime.now()
        );


        return repository.save(savedCustomer);
    }
    
    public Customer updateCustomer(Customer customer) {
        return repository.save(customer);
    }

    public void deleteCustomer(int id) {
        repository.deleteById(id);
    }
    
    public Customer updatePassword(int customerId, String password) {
        Customer customer = repository.findById(customerId)
                .orElseThrow(() ->
                    new CustomerNotFoundException(
                        "Customer with ID " + customerId + " not found"
                    )
                );

        String hashedPassword = passwordEncoder.encode(password);
        customer.setPasswordHash(hashedPassword);

        LocalDateTime now = LocalDateTime.now();
        customer.setPasswordUpdatedAt(now);
        customer.setUpdatedAt(now);

        Customer savedCustomer = repository.save(customer);

        emailService.sendSignupEmail(
                savedCustomer.getEmail(),
                savedCustomer.getFirstName()
        );

        savedCustomer.setSignupEmailSentAt(LocalDateTime.now());

        return repository.save(savedCustomer);
    }
    
    public Customer loginCustomer(String email, String password) {

        Customer customer = repository.findByEmail(email)
                .orElseThrow(() ->
                    new CustomerNotFoundException(
                        "Invalid email or password"
                    )
                );

        if (!customer.isEmailVerified()) {
            throw new RuntimeException(
                "Please verify your email before signing in."
            );
        }

        if (!passwordEncoder.matches(
                password,
                customer.getPasswordHash())) {  // this checks if typed password is equal to the hash

            throw new RuntimeException(
                "Invalid email or password"
            );
        }

        return customer;
    }
    
    public void sendForgotPasswordOtp(String email) {

        Customer customer = repository.findByEmail(email)
                .orElseThrow(() ->
                    new CustomerNotFoundException(
                        "No account found with this email."
                    )
                );

        String otp = String.valueOf(
            100000 + new Random().nextInt(900000)
        );

        LocalDateTime now = LocalDateTime.now();

        customer.setOtp(otp);
        customer.setOtpSentAt(now);
        customer.setForgotPasswordVerified(false);
        customer.setUpdatedAt(now);

        repository.save(customer);

        emailService.sendForgotPasswordOtpEmail(
            customer.getEmail(),
            customer.getFirstName(),
            otp
        );
    }
    
    public void verifyForgotPasswordOtp(
            String email,
            String enteredOtp) {

        Customer customer = repository.findByEmail(email)
                .orElseThrow(() ->
                    new CustomerNotFoundException(
                        "No account found with this email."
                    )
                );

        if (customer.getOtp() == null) {
            throw new RuntimeException(
                "No OTP found. Please request a new OTP."
            );
        }

        if (!customer.getOtp().equals(enteredOtp)) {
            throw new RuntimeException(
                "Invalid OTP."
            );
        }

        LocalDateTime now = LocalDateTime.now();

        if (customer.getOtpSentAt() == null ||
            customer.getOtpSentAt().plusMinutes(5).isBefore(now)) {

            throw new RuntimeException(
                "OTP has expired. Please request a new OTP."
            );
        }

        // OTP is correct
        customer.setForgotPasswordVerified(true);

        customer.setOtp(null);
        customer.setOtpSentAt(null);

        customer.setUpdatedAt(now);

        repository.save(customer);
    }
    
    public void resetForgottenPassword(
            String email,
            String newPassword) {

        Customer customer = repository.findByEmail(email)
                .orElseThrow(() ->
                    new CustomerNotFoundException(
                        "No account found with this email."
                    )
                );

        if (!customer.isForgotPasswordVerified()) {
            throw new RuntimeException(
                "Please verify the OTP before resetting your password."
            );
        }

        String hashedPassword =
                passwordEncoder.encode(newPassword);

        customer.setPasswordHash(hashedPassword);

        LocalDateTime now = LocalDateTime.now();

        customer.setPasswordUpdatedAt(now);
        customer.setUpdatedAt(now);

        // Prevent reusing the same OTP verification
        customer.setForgotPasswordVerified(false);

        repository.save(customer);
    }
}
