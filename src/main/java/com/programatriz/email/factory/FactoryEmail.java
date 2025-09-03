package com.programatriz.email.factory;

import com.programatriz.email.model.SendEmail;

import java.util.Map;

public class FactoryEmail {

    public static final Map<String,Email> list = Map.of(
            "welcome",new EmailWelcome(),
            "valid",new EmailValidCount());

    private FactoryEmail() {
    }

    public static Email createEmail(SendEmail sendEmail){
        if (!list.containsKey(sendEmail.getTypeEmail())) return new EmailAdmin();
        var email = list.get(sendEmail.getTypeEmail());
        email.to = sendEmail.getTo();
        return email;
    }
}
