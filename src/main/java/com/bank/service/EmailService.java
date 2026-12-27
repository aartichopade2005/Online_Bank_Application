package com.bank.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    JavaMailSender mailSender;

    public void sendRegistrationEmail(String email) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(email);

        message.setSubject("Registration Successful - SmartBank");

        message.setText(
            "Dear Customer,\n\n" +
            "Your registration with SmartBank has been completed successfully.\n\n" +
            "Thank you for choosing SmartBank!\n\n" +
            "Regards,\nSmartBank Team"
        );

        mailSender.send(message);
    }
}