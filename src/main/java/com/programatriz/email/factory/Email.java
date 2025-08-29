package com.programatriz.email.factory;

import org.springframework.mail.SimpleMailMessage;

public interface Email {

    SimpleMailMessage getMessae(String to);
}
