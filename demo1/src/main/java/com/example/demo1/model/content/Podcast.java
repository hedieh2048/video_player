package com.example.demo1.model.content;

import model.account.User;

public class Podcast extends Content {
    final private String ownerName;
    public Podcast(String name, boolean isExclusive, String description, int duration, Category category, String link, String cover, String ownerName, User publisher){
        super(name , isExclusive , description , duration , category , link , cover, publisher);
        this.ownerName=ownerName;

    }
    public String getOwnerName() {
        return ownerName;
    }
}
