package com.example.demo1;

import controller.UserController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class SignUpPage implements Initializable {

    @FXML
    private TextField emailField;

    @FXML
    private TextField nameField;

    @FXML
    private TextField passwordField;

    @FXML
    private TextField usernameField;

    @FXML
    private TextField phoneNumberField;

    @FXML
    private ChoiceBox<String> profileChoiceBox;

    @FXML
    private Label messageLable;

    @FXML
    void goEmail(KeyEvent event) {
        if(event.getCode() == KeyCode.ENTER)
            emailField.requestFocus();
    }

    @FXML
    void goName(KeyEvent event) {
        if(event.getCode()== KeyCode.ENTER)
            nameField.requestFocus();

    }

    @FXML
    void goPassword(KeyEvent event) {
        if(event.getCode()== KeyCode.ENTER)
            passwordField.requestFocus();
    }

    @FXML
    void goPhoneNumber(KeyEvent event) {
        if(event.getCode()== KeyCode.ENTER)
            phoneNumberField.requestFocus();
    }

    @FXML
    void submit(ActionEvent event) {
        messageLable.setText(UserController.getUserController().signup(usernameField.getText() , passwordField.getText() , nameField.getText() , emailField.getText() , phoneNumberField.getText() , profileChoiceBox.getValue()));
        if(messageLable.getText().equals("Welcome " + nameField.getText())) {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("category.fxml"));
            try {
                Scene scene = new Scene(fxmlLoader.load(), 600, 400);
                HelloApplication.getStage().setScene(scene);
                HelloApplication.getStage().setTitle("Category");

            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }
    }
    @Override
    public void initialize(URL url , ResourceBundle resourceBundle){
        String path1 = "/com/example/demo1/profile-pics/profile1.jpg";
        String path2 = "/com/example/demo1/profile-pics/profile2.jpg";
        profileChoiceBox.getItems().addAll(path1 , path2);


    }

}
