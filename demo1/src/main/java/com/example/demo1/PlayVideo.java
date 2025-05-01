package com.example.demo1;

import controller.ChannelController;
import controller.UserController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.input.MouseEvent;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;
import model.content.Content;
import model.content.Video;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class PlayVideo implements Initializable {

    private static Video video;

    public static void setVideo(Video video) {
        PlayVideo.video = video;
    }


    private static Scene previousScene;

    public static void setPreviousScene(Scene previousScene) {
        PlayVideo.previousScene = previousScene;
    }

    @FXML
    private Button StopButton;

    @FXML
    private Button backButton;

    @FXML
    private Label channelLabel;

    @FXML
    private Button commentButton;

    @FXML
    private Label homeLabel;

    @FXML
    private Label libraryLabel;

    @FXML
    private Button likeButton;

    @FXML
    private Label likesLabel;

    @FXML
    private MediaView mediaView;

    @FXML
    private Label nameLabel;

    @FXML
    private Button playButton;

    @FXML
    private Button playlistButton;

    @FXML
    private Button puaseButton;

    @FXML
    private Button reportButton;

    @FXML
    private Slider slider;

    @FXML
    private Label subscriptionsLabel;

    @FXML
    private Label viewsLabel;

    private static MediaPlayer mediaPlayer;

    @FXML
    void addToPlaylist(ActionEvent event) {
        AddToPlaylist.setContent(video);
        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Add to Playlist");
        stage.setResizable(false);
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("addToPlaylist.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load() , 300 , 400 );
            stage.setScene(scene);
            stage.showAndWait();

        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    @FXML
    void back(ActionEvent event) {
        HelloApplication.getStage().setScene(previousScene);
    }

    @FXML
    void comment(ActionEvent event) {
        Comment.setContent(video);
        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Comments");
        stage.setResizable(false);
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("comment.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load() , 400 , 400 );
            stage.setScene(scene);
            stage.showAndWait();

        } catch (IOException ex) {
            throw new RuntimeException(ex);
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
    void like(ActionEvent event) {
        if(likeButton.getText().equals("Like")){
            UserController.getUserController().like(video);
            likesLabel.setText(video.getLikes() + " Likes");
            likeButton.setText("Liked");
            likeButton.setStyle("-fx-background-color: white ; -fx-text-fill: black;");
        }

    }

    @FXML
    void pause(ActionEvent event) {
        mediaPlayer.pause();
    }

    @FXML
    void play(ActionEvent event) {
        mediaPlayer.play();
    }

    @FXML
    void report(ActionEvent event) {
        Report.setContent(video);
        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setTitle("Report");
        stage.setResizable(false);
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("report.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load() , 300 , 200 );
            stage.setScene(scene);
            Report.setStage(stage);
            stage.showAndWait();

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
    void viewChannel(MouseEvent event) {
        ChannelPage.setChannel(video.getPublisher().getChannel());
        ChannelPage.setPreviousScene(HelloApplication.getStage().getScene());
        ChannelPage.setPreviousTitle(HelloApplication.getStage().getTitle());
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("channelPage.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load() , 600 , 400 );
            HelloApplication.getStage().setScene(scene);
            HelloApplication.getStage().setTitle(video.getPublisher().getChannel().getName());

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
    void stop(ActionEvent event) {
        mediaPlayer.stop();

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        String path = new File(String.valueOf(video.getLink())).toURI().toString();
        mediaPlayer = new MediaPlayer(new Media(path));
        mediaView.setMediaPlayer(mediaPlayer);

        mediaPlayer.setOnReady(() -> {
            slider.setMax(mediaPlayer.getMedia().getDuration().toSeconds());
        });

        slider.setOnMouseReleased(e -> {
            mediaPlayer.seek(Duration.seconds(slider.getValue()));
        });

        nameLabel.setText(video.getName());
        channelLabel.setText(video.getPublisher().getChannel().getName());
        likesLabel.setText(video.getLikes() + " Likes");
        viewsLabel.setText(video.getViews() + " Views");

        for(Content content : HomePage.getUser().getPlaylists().getFirst().getContents())
            if (content == video) {
                likeButton.setStyle("-fx-background-color: white ; -fx-text-fill: black;");
                likeButton.setText("Liked");
            }
    }
}
