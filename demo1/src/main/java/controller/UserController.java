package controller;

import com.example.demo1.HomePage;
import model.Comment;
import model.Database;
import model.Report;
import model.account.*;
import model.content.*;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class UserController {
    static private UserController userController;
    private User user;

    private UserController() {
    }

    public User getUser() {
        return user;
    }

    public static UserController getUserController() {
        if (userController == null) userController = new UserController();
        return userController;
    }

    public String login(String username, String password) {
        for (User user : Database.getDatabase().getUsers()) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                if(user.isBanned())
                    return "You have been banned";
                this.user = user;
//                MainPanel.setAccount(this.user);
//                UserPanel.setUser(this.user);
                HomePage.setUser(this.user);
                ChannelController.getChannelController().setUser(user);
                return "Welcome back";
            }
        }
        if (username.equals(Admin.getAdmin().getUsername())&& password.equals(Admin.getAdmin().getPassword()))
            return AdminController.getAdminController().login(username , password);

        return "Incorrect username or password";
    }

    public String signup(String username, String password, String name, String email, String phoneNumber, String profilePicture) {
        if (!email.matches("^[\\w.-]+@[a-zA-Z\\d.-]+\\.[a-zA-Z]{2,}$"))
            return "Invalid email";
        if (!phoneNumber.matches("^(\\+98|0)?9\\d{9}$"))
            return "Invalid phone number";
        user = new NormalUser(username, password, name , email, phoneNumber, profilePicture);
//        MainPanel.setAccount(user);
//        UserPanel.setUser(user);
        return "Welcome " + user.getFullName();
    }

    public String addFavoriteCategory(String names) {
        String[] categories = names.split(",");
        for (String categoryName : categories){
            Category category = findCategory(categoryName.trim());
            if(category == null)
                return "Category doesn't exist";
            user.getFavoriteCategories().add(category);
            return "Added to your favorites";
        }
        return null;
    }



    public String editName(String name) {
        user.setFullName(name);
        return "Name changed into : " + name;
    }

    public String editPassword(String password) {
        user.setPassword(password);
        return "Password successfully changed";
    }

    public String createPlaylist(String name) {
        if (user instanceof NormalUser && user.getPlaylists().size() == NormalUser.getMaxPlaylists()) {
            return "You can't create more than " + (NormalUser.getMaxPlaylists()-2) + " playlists";
        }
        if(name.isEmpty())
            return "Please enter a name";
        user.getPlaylists().add(new Playlist(name));
        return "Playlist created";
    }

    public String createPlaylistChannel(String name) {
        if (user.getChannel() == null)
            return "You don't have a channel";
        if (user instanceof NormalUser && user.getChannel().getPlaylists().size() == NormalUser.getMaxPlaylists()) {
            return "You can't create more than " + NormalUser.getMaxPlaylists() + " playlists";
        }
        user.getChannel().getPlaylists().add(new Playlist(name));
        return "Playlist created";
    }

    public String addToPlaylist( Playlist playlist , Content content) {
        if (content == null)
            return "Content ID is invalid";
        if (playlist == null)
            return "Playlist ID is invalid";
        if (user instanceof NormalUser && playlist.getContents().size() == NormalUser.getMaxContentPlaylist()) {
            return "You can't create more than " + NormalUser.getMaxContentPlaylist() + "contents in a playlist";
        }
        playlist.getContents().add(content);
        return "Content added in the playlist";
    }

    public String play(Content content) {
        if(content.isExclusive() && user instanceof NormalUser)
            return "You can't access exclusive contents";
        content.setViews(content.getViews()+1);
        if(content instanceof LiveStream){
            Date now = new Date();
            long milliSecondsDifference = now.getTime()-((LiveStream) content).getScheduledDate().getTime();
            if (milliSecondsDifference > 0 && milliSecondsDifference < content.getDuration()* 1000L)
                ((LiveStream) content).setOnlineViewers(((LiveStream) content).getOnlineViewers()+1);
        }
        return "Play " + content.getCode();


    }

    public String like(Content content) {
        if (content == null)
            return "Content ID is invalid";
        content.setLikes(content.getLikes() + 1);
        addToPlaylist(user.getPlaylists().getFirst() , content);
        return "Liked";
    }

    public String report(Content content, String explanation) {
        if (content == null)
            return "Content ID is invalid";
        new Report(user , content.getCode() , content.getPublisher().getCode() , explanation);
        return "Report submitted";

    }

    public String subscribe(Channel channel) {
        if(channel == null)
            return "Channel ID is invalid";
        user.getSubscriptions().add(channel);
        channel.getFollowers().add(user);
        return "Channel added to your subscriptions";
    }


    public String addComment(Content content, String text) {
        if (content == null)
            return "Content ID is invalid";
        content.getComments().add(new Comment(user , text));
        return "Comment submitted";
    }
    public String getPremium(SubscriptionPlans subscriptionPlan) {
        if(subscriptionPlan == null)
            return "Subscription plan doesn't exist";
        if (user instanceof NormalUser) {
            user = new PremiumUser(user, subscriptionPlan) ;
            Database.getDatabase().getUsers().set(user.getCode(), user);
            HomePage.setUser(user);
            return "Now you are a premium user";
        }
        else{
            Date now = new Date();
            long remainSubscription = ((PremiumUser)user).getEndSubscription().getTime() - now.getTime();
            ((PremiumUser) user).setSubscriptionPlan(subscriptionPlan);
            ((PremiumUser) user).setEndSubscription( new Date(((PremiumUser) user).getEndSubscription().getTime() +remainSubscription));
            return "Subscription plan updated";
        }
    }
    public ArrayList<Channel> channelSortFollowers(){
        ArrayList<Channel> sortedChannels = new ArrayList<Channel>();
        for (Channel channel : Database.getDatabase().getChannels()){

            if (sortedChannels.isEmpty()) {
                sortedChannels.add(channel);
                continue;
            }
                for (int i = 0; i < sortedChannels.size(); i++) {
                    if (channel.getFollowers().size() < sortedChannels.get(i).getFollowers().size()) {
                        sortedChannels.add(i, channel);
                        break;
                    }

                }
            }
        return sortedChannels;
    }
    public ArrayList<Content> likesBaseSort() {
        ArrayList<Content> sortedContents = new ArrayList<Content>();
        for (Content content : Database.getDatabase().getContents()){
            if(content!=null) {
                if (sortedContents.isEmpty()) {
                    sortedContents.add(content);
                    continue;
                }
                for (int i = 0; i < sortedContents.size(); i++) {
                    if (content.getLikes() < sortedContents.get(i).getLikes()) {
                        sortedContents.add(i, content);
                        break;
                    }

                }
            }
        }
        return sortedContents;

    }

    public ArrayList<Content> viewsBaseSort() {
        ArrayList<Content> sortedContents = new ArrayList<Content>();
        for (Content content : Database.getDatabase().getContents()){
            if(content!=null) {
                if (sortedContents.isEmpty()) {
                    sortedContents.add(content);
                    continue;
                }
                for (int i = 0; i < sortedContents.size(); i++) {
                    if (content.getViews() < sortedContents.get(i).getViews()) {
                        sortedContents.add(i, content);
                        break;
                    }

                }
            }
        }
        return sortedContents;
    }
    public String increaseCredit(int value) {
        user.setCredit(user.getCredit()+value);
        return "Your credit increase to " + user.getCredit();
    }

    public String logout() {
        String message = "Goodbye " + user.getFullName();
        user=null;
        return message;
    }
    public Content findContent (String ID){
        return findContent(Integer.parseInt(ID));
    }
    public Content findContent(int contentID){
        for (Content content : Database.getDatabase().getContents())
            if (content.getCode() == contentID)
                return content;
        return null;
    }
    public Channel findChannel (String ID){
        return findChannel(Integer.parseInt(ID));
    }
    public Channel findChannel(int channelID){
        for (Channel channel : Database.getDatabase().getChannels())
            if (channel.getCode() == channelID)
                return channel;
        return null;
    }
    public Playlist findPlaylist (String ID){
        return findPlaylist(Integer.parseInt(ID));
    }
    public Playlist findPlaylist(int playlistID){
        for(Playlist playlist : Database.getDatabase().getPlaylists())
            if (playlist.getCode() == playlistID)
                return playlist;
        return null;
    }
    public User findUser (String ID){
        return findUser(Integer.parseInt(ID));
    }
    public User findUser (int userID){
        for (User user : Database.getDatabase().getUsers())
            if (user.getCode() == userID)
                return user;
        return null;
    }
    public SubscriptionPlans findSubscriptionPlan(String subscriptionPlanName){
        for (SubscriptionPlans subscriptionPlan : SubscriptionPlans.values()) {
            if (subscriptionPlan.name().equalsIgnoreCase(subscriptionPlanName))
                return subscriptionPlan;

        }
        return null;
    }
    public VideoQuality findQuality(String qualityName){
        for (VideoQuality videoQuality : VideoQuality.values()) {
            if (videoQuality.name().equalsIgnoreCase(qualityName))
                return videoQuality;

        }
        return null;
    }
    public VideoFormat findFormat(String videoFormatName){
        for (VideoFormat videoFormat : VideoFormat.values()) {
            if (videoFormat.name().equalsIgnoreCase(videoFormatName))
                return videoFormat;

        }
        return null;
    }


    public Category findCategory(String categoryName){
        for (Category category : Category.values()) {
            if (category.name().equalsIgnoreCase(categoryName))
                return category;

        }
        return null;
    }
    public int toSeconds(String time){
        String[] parts = time.split(":");
        int minutes = Integer.parseInt(parts[0]);
        int seconds = Integer.parseInt(parts[1]);
        return (minutes * 60) + seconds;
    }
    public Date toDate(String stringDate){
        return toDateTime(stringDate + " 00:00:00");

    }
    public Date toDateTime(String stringDate){
        int day = Integer.parseInt(stringDate.substring(0, 2));
        int month = Integer.parseInt(stringDate.substring(3, 5)) - 1;
        int year = Integer.parseInt(stringDate.substring(6, 10));
        int hour = Integer.parseInt(stringDate.substring(11 , 13));
        int minute = Integer.parseInt(stringDate.substring(13 , 15));
        int second = Integer.parseInt(stringDate.substring(15 , 17));
        Calendar calendar = Calendar.getInstance();
        calendar.set(year, Calendar.JANUARY , day , hour , minute , second);
        calendar.set(Calendar.MONTH, month);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();

    }

}
