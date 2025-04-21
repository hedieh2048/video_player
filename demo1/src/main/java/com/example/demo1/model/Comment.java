package com.example.demo1.model;

import model.account.User;

import java.util.Date;

public class Comment {
    private User sender;
    private String text;
    private Date date;
    public Comment(User sender, String text){
        this.sender=sender;
        this.text=text;
        date = new Date();
    }

    public User getSender() {
        return sender;
    }

    public String getText() {
        return text;
    }

    public Date getDate() {
        return date;
    }
}
