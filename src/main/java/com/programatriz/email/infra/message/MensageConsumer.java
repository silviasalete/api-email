package com.programatriz.email.infra.message;

import com.programatriz.email.service.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MensageConsumer {

    @Autowired
    private EmailService emailService;

    private static final Logger LOGGER = LoggerFactory.getLogger(MensageConsumer.class);

//    @RabbitListener(queues = "${app.queue.name}")
    public void receive(UserQueue userQueue){

//        var email = new Email(userQueue.getEmail(),"Welcome", "Body Context");
//        emailService.send(email);
//        LOGGER.info("Sent message to {}",userQueue.getEmail());
    }
}
