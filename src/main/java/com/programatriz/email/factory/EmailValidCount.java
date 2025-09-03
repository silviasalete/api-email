package com.programatriz.email.factory;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;

public class EmailValidCount extends Email{

    @Value("${email.fake}")
    private String FROM;

    private final SimpleMailMessage simpleMailMessage;

    public EmailValidCount() {
        this.simpleMailMessage = new SimpleMailMessage();
        this.simpleMailMessage.setFrom(FROM);
        this.simpleMailMessage.setSubject("Active Count");
        this.simpleMailMessage.setText("Click in link above to active your count");
    }

    @Override
    public SimpleMailMessage getMessage() {
        this.simpleMailMessage.setTo(to);
        return simpleMailMessage;
    }
}
