package com.example.demo1.model.content;

import model.account.User;

public class ShortVideo extends Video{
    private String musicName;
    public ShortVideo(String name, boolean isExclusive, String description, int duration, Category category, String link, String cover, String subtitle, String musicName, User publisher){
        super(name , isExclusive , description , duration , category , link , cover , subtitle , publisher);
        this.musicName=musicName;
    }
    public String getMusicName() {
        return musicName;
    }
}

