package com.example.demo1.model.content;

import model.account.User;

public abstract class Video extends Content {
    final private String subtitle;
    Video(String name , boolean isExclusive , String description , int duration , Category category , String link , String cover , String subtitle ,  User publisher){
        super(name , isExclusive , description , duration , category , link , cover, publisher);
        this.subtitle=subtitle;
    }
    public String getSubtitle() {
        return subtitle;
    }
}
