package com.example.demo1;

import controller.ChannelController;
import controller.UserController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.Database;
import model.content.NormalVideo;
import model.content.VideoFormat;
import model.content.VideoQuality;

import java.net.URL;
import java.util.ResourceBundle;

public class AddVideo implements Initializable {
    private static Stage stage;

    public static void setStage(Stage stage) {
        AddVideo.stage = stage;
    }

    @FXML
    private ChoiceBox<String> categoryChoiceBox;

    @FXML
    private ChoiceBox<String> coverChoiceBox;

    @FXML
    private TextField descriptionField;

    @FXML
    private ChoiceBox<String> exclusiveChoiceBox;

    @FXML
    private TextField nameField;

    @FXML
    private ChoiceBox<String> videoChoiceBox;

    @FXML
    void submit(ActionEvent event) {
        ChannelController.getChannelController().publishNormalVideo(exclusiveChoiceBox.getValue().equals("Yes") , nameField.getText()  , descriptionField.getText() , 0 , UserController.getUserController().findCategory(categoryChoiceBox.getValue()) , videoChoiceBox.getValue() , coverChoiceBox.getValue() , "" , VideoQuality.LOW , VideoFormat.MP4);
        if(ShowPlaylistChannel.getPlaylist() != HomePage.getUser().getChannel().getPlaylists().getFirst())
            ShowPlaylistChannel.getPlaylist().getContents().add(Database.getDatabase().getContents().getLast());
        stage.close();

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        exclusiveChoiceBox.getItems().addAll("Yes" , "No");

        categoryChoiceBox.getItems().addAll("News" , "Game" , "Podcast" , "Music" , "Live" , "Society" , "History");

        String path1 = "/com/example/demo1/video-covers/cover1.png";
        String path2 = "/com/example/demo1/video-covers/cover2.png";
        String path3 = "/com/example/demo1/video-covers/cover3.png";
        String path4 = "/com/example/demo1/video-covers/cover4.png";
        coverChoiceBox.getItems().addAll(path1 , path2 , path3 , path4);

        path1 = "src/main/resources/com/example/demo1/videos/vid1.mp4";
        path2 = "src/main/resources/com/example/demo1/videos/vid2.mp4";
        path3 = "src/main/resources/com/example/demo1/videos/vid3.mp4";
        path4 = "src/main/resources/com/example/demo1/videos/vid4.mp4";
        videoChoiceBox.getItems().addAll(path1 , path2 , path3 , path4);

    }
}
