package com.programatriz.email.infra.message;

import com.programatriz.email.factory.Email;
import com.programatriz.email.factory.FactoryEmail;
import com.programatriz.email.model.SendEmail;
import com.programatriz.email.service.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MensageConsumer {

    @Autowired
    private EmailService emailService;

    private static final Logger LOGGER = LoggerFactory.getLogger(MensageConsumer.class);

    @RabbitListener(queues = "${rabbitmq.queue.email.valid.fail}")
    public void receive(SendEmail sendEmail){
        LOGGER.info("[SEND EMAIL] Sending email to {}",sendEmail.getTo());
        emailService.send(sendEmail);
        LOGGER.info("[SEND EMAIL] Email sent to {}",sendEmail.getTo());
    }
}
