package com.group.rest_demo.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;


import java.time.LocalDateTime;

@Entity
@Table(name = "customers")
public class Customer {
	
    @Id //   ==>marks as primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")  //@Column ===> each instance variable mapped to specific col name in sql
    private int customerId;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "email")
    private String email;

    @Column(name = "phone_number")
    private String phoneNumber;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "password_hash")
    private String passwordHash;

    @Column(name = "account_status")
    private String accountStatus;
    
    @Column(name = "password_updated_at")
    private LocalDateTime passwordUpdatedAt;

    @Column(name = "signup_email_sent_at")
    private LocalDateTime signupEmailSentAt;
    
    @Column(name = "email_verified")
    private boolean emailVerified;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "otp")
    private String otp;

    @Column(name = "otp_sent_at")
    private LocalDateTime otpSentAt;

    @Column(name = "email_verified_at")
    private LocalDateTime emailVerifiedAt;	
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    
    @Column(name = "forgot_password_verified")
    private boolean forgotPasswordVerified;
    
    public Customer() {  //  ==> constuctor instantiates object while retrieving data
    }
    // Getters and Setters

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getPasswordHash() {
		return passwordHash;
	}

	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}

	public String getAccountStatus() {
		return accountStatus;
	}

	public void setAccountStatus(String accountStatus) {
		this.accountStatus = accountStatus;
	}
	
	public LocalDateTime getPasswordUpdatedAt() {
	    return passwordUpdatedAt;
	}

	public void setPasswordUpdatedAt(LocalDateTime passwordUpdatedAt) {
	    this.passwordUpdatedAt = passwordUpdatedAt;
	}

	public LocalDateTime getSignupEmailSentAt() {
	    return signupEmailSentAt;
	}

	public void setSignupEmailSentAt(LocalDateTime signupEmailSentAt) {
	    this.signupEmailSentAt = signupEmailSentAt;
	}
	
	public boolean isEmailVerified() {
	    return emailVerified;
	}

	public void setEmailVerified(boolean emailVerified) {
	    this.emailVerified = emailVerified;
	}

	public String getOtp() {
	    return otp;
	}

	public void setOtp(String otp) {
	    this.otp = otp;
	}

	public LocalDateTime getOtpSentAt() {
	    return otpSentAt;
	}

	public void setOtpSentAt(LocalDateTime otpSentAt) {
	    this.otpSentAt = otpSentAt;
	}

	public LocalDateTime getEmailVerifiedAt() {
	    return emailVerifiedAt;
	}

	public void setEmailVerifiedAt(LocalDateTime emailVerifiedAt) {
	    this.emailVerifiedAt = emailVerifiedAt;
	}
    
	public LocalDateTime getCreatedAt() {
	    return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
	    this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
	    return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
	    this.updatedAt = updatedAt;
	}
	
	public boolean isForgotPasswordVerified() {
	    return forgotPasswordVerified;
	}

	public void setForgotPasswordVerified(boolean forgotPasswordVerified) {
	    this.forgotPasswordVerified = forgotPasswordVerified;
	}
}