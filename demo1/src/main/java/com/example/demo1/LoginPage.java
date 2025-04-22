package com.example.demo1;


import controller.UserController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;
import model.account.User;

import java.io.IOException;

public class LoginPage {
    @FXML
    private PasswordField passwordField;

    @FXML
    private Button submitButton;

    @FXML
    private TextField usernameField;

    @FXML
    private VBox vbox;

    @FXML
    void goNext(KeyEvent event) {
        if(event.getCode()== KeyCode.ENTER)
            passwordField.requestFocus();
    }

    @FXML
    void submit(ActionEvent event) {
        String message = UserController.getUserController().login(usernameField.getText() , passwordField.getText());
        if(message.equals("Incorrect username or password")){
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("signUpPage.fxml"));
            try {
                Scene scene = new Scene(fxmlLoader.load() , 600 , 400 );
                HelloApplication.getStage().setScene(scene);
                HelloApplication.getStage().setTitle("Sign Up");

            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }

    }

}
