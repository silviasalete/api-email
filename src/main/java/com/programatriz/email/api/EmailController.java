package com.programatriz.email.api;

import com.programatriz.email.factory.FactoryEmail;
import com.programatriz.email.model.SendEmail;
import com.programatriz.email.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/email")
public class EmailController {

    @Autowired
    private EmailService emailService;


    @PostMapping
    public boolean send(@RequestBody SendEmail sendEmail){
        return emailService.send(sendEmail);
    }

    @GetMapping
    public Set<String> listType(){
        return FactoryEmail.list.keySet();
    }
}
