package com.programatriz.email.factory;

import com.programatriz.email.model.SendEmail;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;

public class EmailValidCount implements Email{

    @Value("${email.fake}")
    private String FROM;

    private final SimpleMailMessage simpleMailMessage;

    public EmailValidCount() {
        this.simpleMailMessage = new SimpleMailMessage();
        this.simpleMailMessage.setFrom(FROM);
        this.simpleMailMessage.setSubject("Active Count");
        this.simpleMailMessage.setText("Click in link above to active your count");
    }

    public SimpleMailMessage getSimpleMailMessage() {
        return simpleMailMessage;
    }

    @Override
    public SimpleMailMessage getMessae(String to) {
        this.simpleMailMessage.setTo(to);
        return simpleMailMessage;
    }
}
