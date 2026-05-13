package com.example.event.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    // OTP mail
    public void sendOtp(String toEmail, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("vasireddysravanthi5@gmail.com");   // ADD THIS
        message.setTo(toEmail);
        message.setSubject("OTP Verification");
        message.setText("Your OTP is: " + otp);

        mailSender.send(message);
    }

    // Registration success mail
    public void sendEmail(String toEmail, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("vasireddysravanthi5@gmail.com");   // ADD THIS
        message.setTo(toEmail);
        message.setSubject("Registration Successful");
        message.setText(text);

        mailSender.send(message);
    }
}