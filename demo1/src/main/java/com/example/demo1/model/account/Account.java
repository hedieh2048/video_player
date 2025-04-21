package com.example.demo1.model.account;

public abstract class Account {
    private String username;
    private String password;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String profileCover;
    Account(String username , String password , String fullName , String email , String phoneNumber , String profileCover){
        this.username=username;
        this.password=password;
        this.fullName=fullName;
        this.email=email;
        this.phoneNumber=phoneNumber;
        this.profileCover=profileCover;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getProfileCover() {
        return profileCover;
    }

}
