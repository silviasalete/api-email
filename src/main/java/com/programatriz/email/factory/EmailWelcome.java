package com.programatriz.email.factory;

import com.programatriz.email.model.SendEmail;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;

public class EmailWelcome implements Email{

    @Value("${email.fake}")
    private String FROM;

    private final SimpleMailMessage simpleMailMessage;

    public EmailWelcome() {
        this.simpleMailMessage = new SimpleMailMessage();
        this.simpleMailMessage.setFrom(FROM);
        this.simpleMailMessage.setSubject("Welcome");
        this.simpleMailMessage.setText("Welcome to System Name");
    }

    @Override
    public SimpleMailMessage getMessae(String to) {
        this.simpleMailMessage.setTo(to);
        return simpleMailMessage;
    }
}