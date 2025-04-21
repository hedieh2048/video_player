package com.example.demo1.model.account;

public class Admin extends Account{
    private static Admin admin;
    private Admin(String username , String password , String fullName , String email , String phoneNumber , String profileCover){
        super(username , password , fullName , email , phoneNumber , profileCover);

    }
    public static Admin getAdmin(String username , String password , String fullName , String email , String phoneNumber , String profileCover){
        if (admin == null)admin = new Admin(username , password , fullName , email , phoneNumber , profileCover);
        return admin;
    }
    public static Admin getAdmin() {
        return admin;
    }
}
