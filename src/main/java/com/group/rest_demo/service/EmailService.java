package com.group.rest_demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;


    // ==================================================
    // SIGNUP OTP EMAIL
    // ==================================================

    public void sendOtpEmail(
            String toEmail,
            String firstName,
            String otp) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(toEmail);

        message.setSubject(
            "Verify Your Ecommerce Account"
        );

        message.setText(
            "Hi " + firstName + ",\n\n" +
            "Thank you for signing up with our Ecommerce Store.\n\n" +
            "Your verification OTP is: " + otp + "\n\n" +
            "This OTP is valid for 5 minutes.\n\n" +
            "Please do not share this OTP with anyone.\n\n" +
            "Regards,\n" +
            "Ecommerce Team"
        );

        mailSender.send(message);
    }


    // ==================================================
    // SIGNUP SUCCESS EMAIL
    // ==================================================

    public void sendSignupEmail(
            String toEmail,
            String firstName) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(toEmail);

        message.setSubject(
            "Welcome to our Ecommerce Store!"
        );

        message.setText(
            "Hi " + firstName + ",\n\n" +
            "Your account has been successfully created.\n\n" +
            "Thank you for signing up!\n\n" +
            "Regards,\n" +
            "Ecommerce Team"
        );

        mailSender.send(message);
    }


    // ==================================================
    // FORGOT PASSWORD OTP EMAIL
    // ==================================================

    public void sendForgotPasswordOtpEmail(
            String toEmail,
            String firstName,
            String otp) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(toEmail);

        message.setSubject(
            "Reset Your Ecommerce Password"
        );

        message.setText(
            "Hi " + firstName + ",\n\n" +
            "We received a request to reset your password.\n\n" +
            "Your password reset OTP is: " + otp + "\n\n" +
            "This OTP is valid for 5 minutes.\n\n" +
            "If you did not request a password reset, " +
            "please ignore this email.\n\n" +
            "Regards,\n" +
            "Ecommerce Team"
        );

        mailSender.send(message);
    }
}