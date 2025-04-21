package com.example.demo1.model.content;

import model.account.User;

public class NormalVideo extends Video{
    VideoQuality quality;
    VideoFormat format;
    public NormalVideo(String name, boolean isExclusive, String description, int duration, Category category, String link, String cover, String subtitle, VideoQuality quality, VideoFormat format, User publisher){
        super(name , isExclusive , description , duration , category , link , cover , subtitle , publisher);
        this.quality=quality;
        this.format=format;
    }
    public VideoQuality getQuality() {
        return quality;
    }

    public VideoFormat getFormat() {
        return format;
    }
}

