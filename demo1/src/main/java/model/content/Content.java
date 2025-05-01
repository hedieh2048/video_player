package model.content;

import model.Comment;
import model.Database;
import model.account.User;

import java.util.ArrayList;
import java.util.Date;

public abstract class Content {
    final private int code;
    final private String name;
    final private boolean isExclusive;
    final private String description;
    final private int duration;
    private int views;
    private int likes;
    final private Date releasedDate;
    final private Category category;
    final private String link;
    final private String cover;
    private ArrayList<Comment> comments = new ArrayList<Comment>();
    private static int count = 0;
    private User publisher;
    Content(String name , boolean isExclusive , String description , int duration , Category category , String link , String cover , User publisher){
        code= ++count;
        this.name=name;
        this.isExclusive=isExclusive;
        this.description=description;
        this.duration=duration;
        this.releasedDate=new Date();
        this.category=category;
        this.link=link;
        this.cover=cover;
        this.publisher = publisher;
        Database.getDatabase().getContents().add(this);
    }
    public int getCode() {
        return code;
    }
    public String getName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public int getDuration() {
        return duration;
    }

    public void setViews(int views) {
        if (views == this.views+1) this.views = views;
    }

    public int getViews() {
        return views;
    }
    public void setLikes(int likes) {
        if (likes == this.likes+1) this.likes = likes;
    }

    public int getLikes() {
        return likes;
    }

    public ArrayList<Comment> getComments() {
        return comments;
    }

    public Date getReleasedDate() {
        return releasedDate;
    }

    public Category getCategory() {
        return category;
    }

    public String getLink() {
        return link;
    }
    public String getCover() {
        return cover;
    }
    public boolean isExclusive(){
        return isExclusive;
    }
    public User getPublisher() {
        return publisher;
    }

}
