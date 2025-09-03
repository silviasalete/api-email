package com.programatriz.email.factory;

import org.springframework.mail.SimpleMailMessage;

public abstract class Email {

    public String to;
    public abstract SimpleMailMessage getMessage();
    void setTo(String to){
        this.to = to;
    };

    public String getTo() {
        return to;
    }
}
