package com.programatriz.email.factory;

import com.programatriz.email.model.SendEmail;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;

public class EmailAdmin implements Email{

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
    }

    @Override
    public SimpleMailMessage getMessae(String to) {
        this.simpleMailMessage.setTo(EMAIL_ADMIN);
        return simpleMailMessage;
    }
}
