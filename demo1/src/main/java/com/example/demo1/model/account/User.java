package com.example.demo1.model.account;

import model.Database;
import model.content.Category;
import model.content.Channel;
import model.content.Playlist;

import java.util.ArrayList;

public abstract class User extends Account{
    private static int count;
    private int code = ++count;
    private int credit;
    private ArrayList<Playlist> playlists = new ArrayList<Playlist>();
    private Channel channel;
    private ArrayList<Channel> subscriptions = new ArrayList<Channel>();
    private ArrayList<Category> favoriteCategories = new ArrayList<Category>();
    private boolean isBanned;
    User(String username , String password , String fullName , String email , String phoneNumber , String profileCover){
        super(username , password , fullName , email , phoneNumber , profileCover);
        Database.getDatabase().getUsers().add(this);
        playlists.add(new Playlist("Liked"));
        playlists.add(new Playlist("Watch Later"));
    }
    User(String username , String password , String fullName , String email , String phoneNumber , String profileCover , int code , int credit , ArrayList<Playlist> playlists , Channel channel , ArrayList<Channel> subscriptions , ArrayList<Category> favoriteCategories){
        super(username , password , fullName , email , phoneNumber , profileCover);
        this.code=code;
        this.playlists = playlists;
        this.channel=channel;
        this.subscriptions=subscriptions;
        this.favoriteCategories=favoriteCategories;
        Database.getDatabase().getUsers().set(code , this);
    }
    public int getCode() {
        return code;
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        this.credit = credit;
    }

    public ArrayList<Playlist> getPlaylists() {
        return playlists;
    }

    public Channel getChannel() {
        return channel;
    }

    public void setChannel(Channel channel) {
        this.channel = channel;
    }

    public ArrayList<Channel> getSubscriptions() {
        return subscriptions;
    }

    public ArrayList<Category> getFavoriteCategories() {
        return favoriteCategories;
    }

    public void setFavoriteCategories(ArrayList<Category> favoriteCategories) {
        this.favoriteCategories = favoriteCategories;
    }

    public boolean isBanned() {
        return isBanned;
    }

    public void setBanned(boolean banned) {
        isBanned = banned;
    }
}
