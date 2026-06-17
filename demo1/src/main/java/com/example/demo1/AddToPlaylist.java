package com.example.demo1;

import controller.UserController;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import model.content.Content;
import model.content.Playlist;

import java.net.URL;
import java.util.ResourceBundle;

public class AddToPlaylist implements Initializable {
    private static Content content;

    public static void setContent(Content content) {
        AddToPlaylist.content = content;
    }

    @FXML
    private VBox playlistsVBox;
    @FXML
    private Label messageLabel;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        for(Playlist playlist : HomePage.getUser().getPlaylists()){
            if(playlist == HomePage.getUser().getPlaylists().getFirst())
                continue;
            Label label = new Label(playlist.getName());
            label.setStyle("-fx-background-color: white ; -fx-font-size: 15px; -fx-padding: 10 10 10 10;");
            playlistsVBox.getChildren().add(label);

            label.setOnMouseClicked(event -> {
                if(label.getStyle().equals("-fx-background-color: white ; -fx-font-size: 15px; -fx-padding: 10 10 10 10;")){
                    messageLabel.setText(UserController.getUserController().addToPlaylist(playlist , content));
                    if(messageLabel.getText().equals("Content added in the playlist"))
                        label.setStyle("-fx-background-color: lightblue ; -fx-font-size: 15px; -fx-padding: 10 10 10 10;");
                }
            });

        }
    }
}
