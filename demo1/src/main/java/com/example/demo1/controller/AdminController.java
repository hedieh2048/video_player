package com.example.demo1.controller;

import model.Database;
import model.Report;
import model.account.Admin;
import model.account.User;
import model.content.Content;
import view.MainPanel;

public class AdminController {
    static private AdminController adminController;
    private Admin admin;
    private AdminController(){}

    public static AdminController getAdminController() {
        if (adminController == null)adminController = new AdminController();
        return adminController;
    }
    public String login(String username , String password){
        if(username.equals(Admin.getAdmin().getUsername()) && password.equals(Admin.getAdmin().getPassword())){
            admin = Admin.getAdmin();
            MainPanel.setAccount(admin);
            return "Hello admin";
        }
        else
            return "Incorrect username or password";
    }
    public String confirmReport(Report report){
        if(report == null)
            return "Invalid report ID";
        Content content = UserController.getUserController().findContent(report.getContentID());
        User user = UserController.getUserController().findUser(report.getReportedUser());
        if(content == null || user == null)
            return "Invalid report";
        Database.getDatabase().getContents().remove(content);
        Database.getDatabase().getReports().remove(report);
        user.setBanned(true);
        return "User " + user.getCode() + " got banned and content  got removed";
    }
    public String rejectReport(Report report){
        if (report == null)
            return "Invalid content ID";
        Database.getDatabase().getReports().remove(report);
        return "Report was rejected";

    }
    public String unbanUser(User user){
        if (user == null)
            return "Invalid user ID";
        user.setBanned(false);
        return "User got unbanned";
    }
    public Report findReport(String ID){
        return findReport(Integer.parseInt(ID));
    }
    public Report findReport(int reportID){
        for (Report report : Database.getDatabase().getReports())
            if (report.getCode() == reportID)
                return report;
        return null;
    }
}
