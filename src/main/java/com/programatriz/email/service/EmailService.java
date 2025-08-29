package com.programatriz.email.service;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.programatriz.email.factory.Email;
import com.programatriz.email.factory.FactoryEmail;
import com.programatriz.email.model.SendEmail;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.slf4j.Marker;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger LOGGER = LoggerFactory.getLogger(EmailService.class);

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public boolean send(SendEmail sendEmail){
        try {
            MDC.put("sendEmail", sendEmail.toString());
            Email email = FactoryEmail.createEmail(sendEmail.typeEmail());
            mailSender.send(email.getMessae(sendEmail.to()));
            return true;
        } catch (Exception e){
            LOGGER.error("ERRO AO ENVIAR EMAIL {}",sendEmail);
            return false;
        }finally {
            MDC.clear();
        }
    }
}
