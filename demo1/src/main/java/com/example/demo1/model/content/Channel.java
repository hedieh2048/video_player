package com.example.demo1.model.content;

import model.Database;
import model.account.User;

import java.util.ArrayList;

public class Channel {
    static private int count;
    private int code;
    private String name;
    private String description;
    private String cover;
    private String ownerName;
    private ArrayList<Playlist> playlists = new ArrayList<Playlist>();
    private ArrayList<User> followers = new ArrayList<User>();
    public Channel(String name , String description , String cover , String ownerName){
        this.code=++count;
        this.name=name;
        this.description=description;
        this.cover=cover;
        this.ownerName=ownerName;
        playlists.add(new Playlist("All Contents"));
        Database.getDatabase().getChannels().add(this);
    }
    public int getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCover() {
        return cover;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public ArrayList<Playlist> getPlaylists() {
        return playlists;
    }

    public ArrayList<User> getFollowers() {
        return followers;
    }
}
