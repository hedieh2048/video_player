package com.example.demo1;

import controller.ChannelController;
import controller.UserController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import model.account.User;
import model.content.Channel;
import model.content.Playlist;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class ShowUserChannel implements Initializable {

    User user = HomePage.getUser();
    Channel channel = user.getChannel();

    @FXML
    private Label channelLabel;

    @FXML
    private Button createPlaylistButton;

    @FXML
    private Label descriptionLabel;

    @FXML
    private Label homeLabel;

    @FXML
    private Label libraryLabel;

    @FXML
    private Label messageLabel;

    @FXML
    private Label nameLabel;

    @FXML
    private Label ownerLabel;

    @FXML
    private HBox playlistsHBox;

    @FXML
    private ImageView profileImageView;

    @FXML
    private Label subcribersLabel;

    @FXML
    private Label subscriptionsLabel;

    @FXML
    void createPlaylist(ActionEvent event) {
        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Create Playlist");
        stage.setResizable(false);
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("createPlaylist.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load() , 350 , 200 );
            stage.setScene(scene);
            CreatePlaylist.setStage(stage);
            stage.showAndWait();

        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
        String playlistName = CreatePlaylist.getPlaylistName();
        String message = ChannelController.getChannelController().createPlaylistChannel(playlistName);
        messageLabel.setText(message);
        if(message.equals("Playlist created")) {
            Separator separator = new Separator();
            separator.setOrientation(Orientation.VERTICAL);
            Label label = new Label(playlistName);
            playlistsHBox.getChildren().addAll(label, separator);
            label.setOnMouseClicked(e -> {
                ShowPlaylist.setPlaylist(channel.getPlaylists().getLast());
                FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("showPlaylist.fxml"));
                try {
                    Scene scene = new Scene(loader.load(), 600, 400);
                    HelloApplication.getStage().setScene(scene);
                    HelloApplication.getStage().setTitle(user.getPlaylists().getLast().getName());

                } catch (IOException ex) {
                    throw new RuntimeException(ex);

                }
            });
        }
    }

    @FXML
    void goHome(MouseEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("homePage.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load() , 600 , 400 );
            HelloApplication.getStage().setScene(scene);
            HelloApplication.getStage().setTitle("Home");

        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }

    }

    @FXML
    void goLibrary(MouseEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("library.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load() , 600 , 400 );
            HelloApplication.getStage().setScene(scene);
            HelloApplication.getStage().setTitle("Library");

        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    @FXML
    void showChannel(MouseEvent event) {
        if(user.getChannel()==null){
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Create Channel");
            stage.setResizable(false);
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("createChannel.fxml"));
            try {
                Scene scene = new Scene(fxmlLoader.load() , 400 , 300 );
                stage.setScene(scene);
                CreateChannel.setStage(stage);
                stage.showAndWait();

            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            String name = CreateChannel.getChannelName();
            String description = CreateChannel.getChannelDescription();
            String cover = CreateChannel.getChannelCover();
            ChannelController.getChannelController().createChannel(name, description, cover);
        }

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("showUserChannel.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load() , 600 , 400 );
            HelloApplication.getStage().setScene(scene);
            HelloApplication.getStage().setTitle(user.getChannel().getName());

        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    @FXML
    void showSubscriptions(MouseEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("subscriptions.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load() , 600 , 400 );
            HelloApplication.getStage().setScene(scene);
            HelloApplication.getStage().setTitle("Subscriptions");

        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        profileImageView.setImage(new Image(getClass().getResource(channel.getCover()).toExternalForm()));
        nameLabel.setText(channel.getName());
        subcribersLabel.setText(channel.getFollowers().size() + " Subscribers");
        descriptionLabel.setText(channel.getDescription());
        ownerLabel.setText("Owner: " + channel.getOwnerName());

        playlistsHBox.setAlignment(Pos.CENTER_LEFT);

        for(Playlist playlist : channel.getPlaylists()) {
            Separator separator = new Separator();
            separator.setOrientation(Orientation.VERTICAL);
            Label label = new Label(playlist.getName());
            playlistsHBox.getChildren().addAll(label, separator);
            label.setOnMouseClicked(event -> {
                ShowPlaylistChannel.setPlaylist(playlist);
                FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("showPlaylistChannel.fxml"));
                try {
                    Scene scene = new Scene(fxmlLoader.load(), 600, 400);
                    HelloApplication.getStage().setScene(scene);
                    HelloApplication.getStage().setTitle(playlist.getName());

                } catch (IOException ex) {
                    throw new RuntimeException(ex);

                }
            });
        }
    }




}




