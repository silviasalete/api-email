package com.programatriz.email.factory;

import java.util.Map;

public class FactoryEmail {

    public static final Map<String,Email> list = Map.of(
            "welcome",new EmailWelcome(),
            "valid",new EmailValidCount());

    private FactoryEmail() {
    }

    public static Email createEmail(String typeEmail){
        if (!list.containsKey(typeEmail)) return new EmailAdmin();
        return list.get(typeEmail);
    }
}
