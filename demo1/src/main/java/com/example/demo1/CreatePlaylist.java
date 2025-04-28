package com.example.demo1;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

public class CreatePlaylist {
    private static Stage stage;

    private static String playlistName;

    public static String getPlaylistName() {
        return playlistName;
    }

    public static void setStage(Stage stage) {
        CreatePlaylist.stage = stage;
    }

    @FXML
    private TextField nameField;

    @FXML
    private Button submitButton;

    @FXML
    void submit(ActionEvent event) {
        playlistName=nameField.getText();
        stage.close();

    }
    @FXML
    void fireSubmit(KeyEvent event) {
        if (event.getCode()== KeyCode.ENTER)
            submitButton.fire();
    }

}
