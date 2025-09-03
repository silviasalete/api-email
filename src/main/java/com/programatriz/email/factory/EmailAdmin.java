package com.programatriz.email.factory;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;

public class EmailAdmin extends Email{

    @Value("${email.fake}")
    private String FROM;

    @Value("${email.admin}")
    public String EMAIL_ADMIN;

    private final SimpleMailMessage simpleMailMessage;


    public EmailAdmin() {
        this.simpleMailMessage = new SimpleMailMessage();
        this.simpleMailMessage.setFrom(FROM);
        this.simpleMailMessage.setSubject("Error send email");
        this.simpleMailMessage.setText("Happened some a error in API_EMAIL to send email");
        this.simpleMailMessage.setTo(EMAIL_ADMIN);
    }

    @Override
    public SimpleMailMessage getMessage() {
        return simpleMailMessage;
    }
}
