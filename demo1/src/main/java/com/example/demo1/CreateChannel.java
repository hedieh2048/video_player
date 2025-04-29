package com.example.demo1;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class CreateChannel implements Initializable {
    private static Stage stage;

    private static String channelName;
    private static String channelDescription;
    private static String channelCover;

    public static String getPlaylistName() {
        return channelName;
    }

    public static String getChannelDescription() {
        return channelDescription;
    }

    public static String getChannelCover() {
        return channelCover;
    }

    public static void setStage(Stage stage) {
        CreateChannel.stage = stage;
    }

    @FXML
    private TextField descriptionField;

    @FXML
    private ChoiceBox<String> imageChoiceBox;

    @FXML
    private TextField nameField;

    @FXML
    private Button submitButton;

    @FXML
    void fireSubmit(KeyEvent event) {
        if(event.getCode() == KeyCode.ENTER)
            submitButton.fire();
    }

    @FXML
    void goNext(KeyEvent event) {
        if(event.getCode() == KeyCode.ENTER)
            descriptionField.requestFocus();
    }

    @FXML
    void submit(ActionEvent event) {
        channelName = nameField.getText();
        channelDescription = descriptionField.getText();
        channelCover = imageChoiceBox.getValue();
        stage.close();
    }
    @Override
    public void initialize(URL url , ResourceBundle resourceBundle){
        String path1 = "/com/example/demo1/profile-pics/channel1.jpg";
        String path2 = "/com/example/demo1/profile-pics/channel2.jpg";
        imageChoiceBox.getItems().addAll(path1 , path2);


    }

}
