package controller;

import model.account.NormalUser;
import model.account.User;
import model.content.*;

import java.util.Date;


public class ChannelController {
    static private ChannelController channelController;
    private User user;
    private Channel channel;
    private ChannelController(){
    }

    public void setUser(User user) {
        this.user = user;
    }

    public static ChannelController getChannelController() {
        if (channelController == null)channelController = new ChannelController();
        return channelController;
    }
    public String createChannel(String name , String description , String cover){
        if(channel!=null)
            return "You already have a channel";
        user.setChannel(new Channel(name , description , cover , user.getFullName()));
        channel=user.getChannel();
        return "Channel created";
    }
    public String viewChannel(){
        return null;
    }
    public String publishPodcast(boolean isExclusive , String title , String description , int duration , Category category , String link , String cover , String podcaster){
        Podcast podcast = new Podcast(title , isExclusive , description , duration , category , link , cover , podcaster , user);
        channel.getPlaylists().getFirst().getContents().add(podcast);
        return "Podcast published";
    }
    public String publishNormalVideo(boolean isExclusive , String title , String description , int duration , Category category , String link , String cover , String subtitle , VideoQuality quality , VideoFormat format){
        NormalVideo video = new NormalVideo(title , isExclusive , description , duration , category , link , cover , subtitle , quality , format , user);
        channel.getPlaylists().getFirst().getContents().add(video);
        return "Video published";
    }
    public String publishShortVideo(boolean isExclusive , String title , String description , int duration , Category category , String link , String cover , String subtitle , String audioTitle){
       if(duration > 30)
           return "Video is too long";
       ShortVideo video = new ShortVideo(title , isExclusive , description , duration , category , link , cover , subtitle , audioTitle , user);
        channel.getPlaylists().getFirst().getContents().add(video);
        return "Video published";
    }
    public String publishLiveStream(boolean isExclusive , String title , String description , int duration , Category category , String link , String cover , String subtitle , Date scheduledDate){
        LiveStream liveStream = new LiveStream(title , isExclusive , description , duration , category , link , cover , subtitle , 0 , scheduledDate , user);
        channel.getPlaylists().getFirst().getContents().add(liveStream);
        return "Video published";
    }
    public String showChannelContent(){
        return null;
    }
    public String showChannelSubscriber(){
        return null;
    }
    public String createPlaylist(String name) {
        if (user instanceof NormalUser && user.getPlaylists().size() == NormalUser.getMaxPlaylists()) {
            return "You can't create more than " + NormalUser.getMaxPlaylists() + " playlists";
        }
        user.getPlaylists().add(new Playlist(name));
        return "Playlist created";
    }

    public String createPlaylistChannel(String name) {
        if (user instanceof NormalUser && channel.getPlaylists().size() == NormalUser.getMaxPlaylists()+1) {
            return "You can't create more than " + NormalUser.getMaxPlaylists() + " playlists";
        }
        if(name.isEmpty())
            return "Please enter a name";
        channel.getPlaylists().add(new Playlist(name));
        return "Playlist created";
    }
    public String addToPlaylist(Playlist playlist , Content content) {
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
    public String editName(String name){
        channel.setName(name);
        return "Name changed to " + name;
    }
    public String editDescription(String description){
        channel.setDescription(description);
        return "Description updated";
    }
}
