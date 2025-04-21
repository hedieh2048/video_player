package com.example.demo1.model.content;

import model.Database;

import java.util.ArrayList;

public class Playlist {
    static private int count;
    private int code;
    private String name;
    private ArrayList<Content> contents = new ArrayList<Content>();
   public Playlist(String name){
        this.code=++count;
        this.name=name;
        Database.getDatabase().getPlaylists().add(this);
    }

    public int getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Content> getContents() {
        return contents;
    }
}
