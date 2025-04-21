package com.example.demo1.model.content;

import model.account.User;

import java.util.Date;

public class LiveStream extends Video{
    int onlineViewers;
    Date scheduledDate;
    public LiveStream(String name, boolean isExclusive, String description, int duration, Category category, String link, String cover, String subtitle, int onlineViewers, Date scheduledDate, User publisher){
        super(name , isExclusive , description , duration , category , link , cover , subtitle , publisher);
        this.onlineViewers=onlineViewers;
        this.scheduledDate=scheduledDate;
    }

    public void setOnlineViewers(int onlineViewers) {
        this.onlineViewers = onlineViewers;
    }
    public int getOnlineViewers() {
        return onlineViewers;
    }
    public Date getScheduledDate() {
        return scheduledDate;
    }
}
