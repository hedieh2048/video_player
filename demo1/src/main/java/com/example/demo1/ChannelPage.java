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
import model.content.Channel;
import model.content.Playlist;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class ChannelPage implements Initializable {
    private static Channel channel;

    public static void setChannel(Channel channel) {
        ChannelPage.channel = channel;
    }

    private static Scene previousScene;
    private static String previousTitle;

    public static void setPreviousScene(Scene previousScene) {
        ChannelPage.previousScene = previousScene;
    }

    public static void setPreviousTitle(String previousTitle) {
        ChannelPage.previousTitle = previousTitle;
    }

    @FXML
    private Label channelLabel;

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
    private Button subscribeButton;

    @FXML
    private Label subscriptionsLabel;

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
        if(HomePage.getUser().getChannel()==null){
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
            HelloApplication.getStage().setTitle(HomePage.getUser().getChannel().getName());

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

    @FXML
    void subscribe(ActionEvent event) {
        if(subscribeButton.getText().equals("Subscribe")) {
            UserController.getUserController().subscribe(channel);
            subscribeButton.setText("Subscribed");
            subscribeButton.setStyle("-fx-background-color: white ; -fx-text-fill: black;");
        }
    }

    @FXML
    void back(ActionEvent event) {
        HelloApplication.getStage().setScene(previousScene);
        HelloApplication.getStage().setTitle(previousTitle);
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
                ShowPlaylist.setPlaylist(playlist);
                ShowPlaylist.setPreviousScene(HelloApplication.getStage().getScene());
                ShowPlaylist.setPreviousTitle(HelloApplication.getStage().getTitle());
                FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("showPlaylist.fxml"));
                try {
                    Scene scene = new Scene(fxmlLoader.load(), 600, 400);
                    HelloApplication.getStage().setScene(scene);
                    HelloApplication.getStage().setTitle(playlist.getName());

                } catch (IOException ex) {
                    throw new RuntimeException(ex);

                }
            });
        }
        for(Channel userChannel : HomePage.getUser().getSubscriptions())
            if(userChannel == channel) {
                subscribeButton.setStyle("-fx-background-color: white ; -fx-text-fill: black;");
                subscribeButton.setText("Subscribed");
            }

    }


}
