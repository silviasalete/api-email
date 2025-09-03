package com.programatriz.email.model;

import java.io.Serializable;

public class SendEmail implements Serializable {
    private String to;
    private String typeEmail;

    public SendEmail(String to, String typeEmail) {
        this.to = to;
        this.typeEmail = typeEmail;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getTypeEmail() {
        return typeEmail;
    }

    public void setTypeEmail(String typeEmail) {
        this.typeEmail = typeEmail;
    }
}