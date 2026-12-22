package com.group.rest_demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.group.rest_demo.model.Customer;
import com.group.rest_demo.model.PasswordRequest;
import com.group.rest_demo.model.LoginRequest;
import com.group.rest_demo.service.CustomerService;
import com.group.rest_demo.model.OtpRequest;
import com.group.rest_demo.model.ForgotPasswordRequest;
import com.group.rest_demo.model.ForgotPasswordOtpRequest;
import com.group.rest_demo.model.ResetPasswordRequest;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService service;

    @GetMapping
    public List<Customer> getAllCustomers() {
        return service.getAllCustomers();
    }

    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable int id) {
        return service.getCustomerById(id);
    }

    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        return service.createCustomer(customer);
    }

    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable int id,
                                   @RequestBody Customer customer) {
        customer.setCustomerId(id);
        return service.updateCustomer(customer);
    }
    
    @PutMapping("/{customerId}/password")
    public Customer updatePassword(
            @PathVariable int customerId,
            @RequestBody PasswordRequest request) {

        return service.updatePassword(customerId, request.getPassword());
    }

    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable int id) {
        service.deleteCustomer(id);
        return "Customer deleted successfully";
    }
    
    //verifying otp
    @PutMapping("/{customerId}/verify-otp")
    public Customer verifyOtp(
            @PathVariable int customerId,
            @RequestBody OtpRequest request) {

        return service.verifyOtp(
            customerId,
            request.getOtp()
        );
    }
    
    @PostMapping("/login")
    public Customer login(@RequestBody LoginRequest request) {

        return service.loginCustomer(
            request.getEmail(),
            request.getPassword()
        );
    }
    
    @PostMapping("/forgot-password/send-otp")
    public String sendForgotPasswordOtp(
            @RequestBody ForgotPasswordRequest request) {

        service.sendForgotPasswordOtp(
            request.getEmail()
        );

        return "OTP sent successfully.";
    }
    
    @PostMapping("/forgot-password/verify-otp")
    public String verifyForgotPasswordOtp(
            @RequestBody ForgotPasswordOtpRequest request) {

        service.verifyForgotPasswordOtp(
            request.getEmail(),
            request.getOtp()
        );

        return "OTP verified successfully.";
    }
    
    @PutMapping("/forgot-password/reset")
    public String resetForgottenPassword(
            @RequestBody ResetPasswordRequest request) {

        service.resetForgottenPassword(
            request.getEmail(),
            request.getNewPassword()
        );

        return "Password reset successfully.";
    }
}