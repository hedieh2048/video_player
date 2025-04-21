package com.example.demo1.model;

import model.account.User;
import model.content.Channel;
import model.content.Content;
import model.content.Playlist;

import java.util.ArrayList;

public class Database {
    static private Database database;
    private ArrayList<User> users;
    private ArrayList<Content> contents;
    private ArrayList<Report> reports;
    private ArrayList<Channel> channels;
    private ArrayList<Playlist> playlists;
    private Database(){
        users = new ArrayList<User>();
        contents = new ArrayList<Content>();
        reports = new ArrayList<Report>();
        channels = new ArrayList<Channel>();
        playlists = new ArrayList<Playlist>();
    }
    public static Database getDatabase(){
        if(database == null)database = new Database();
        return database;
    }

    public ArrayList<User> getUsers() {
        return users;
    }

    public ArrayList<Content> getContents() {
        return contents;
    }

    public ArrayList<Report> getReports() {
        return reports;
    }

    public ArrayList<Channel> getChannels() {
        return channels;
    }

    public ArrayList<Playlist> getPlaylists() {
        return playlists;
    }
}