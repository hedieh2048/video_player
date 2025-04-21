package com.example.demo1.model.account;

public class NormalUser extends User{
    static final private int MAX_CONTENT_PLAYLIST = 10;
    static final private int MAX_PLAYLISTS = 3;
   public NormalUser(String username , String password , String fullName , String email , String phoneNumber , String profileCover ){
        super(username , password , fullName , email , phoneNumber , profileCover);
    }

    public static int getMaxContentPlaylist() {
        return MAX_CONTENT_PLAYLIST;
    }

    public static int getMaxPlaylists() {
        return MAX_PLAYLISTS;
    }
}
