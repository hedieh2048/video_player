package com.example.demo1.model;

import model.account.User;

public class Report {
     private static int count;
     private int code = ++count;
     private User reporter;
     private int contentID;
     private int reportedUser;
     private String description;
     public Report(User reporter, int contentID, int reportedUser, String description){
         this.reporter=reporter;
         this.contentID=contentID;
         this.reportedUser=reportedUser;
         this.description=description;
         Database.getDatabase().getReports().add(this);
     }

    public int getCode() {
        return code;
    }

    public User getReporter() {
        return reporter;
    }

    public int getContentID() {
        return contentID;
    }

    public int getReportedUser() {
        return reportedUser;
    }

    public String getDescription() {
        return description;
    }
}
