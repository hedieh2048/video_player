package com.example.demo1;


import controller.UserController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class LoginPage {
    @FXML
    private Label messageLabel;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button submitButton;

    @FXML
    private Button signUpButton;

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
    void goSubmit(KeyEvent event) {
        if (event.getCode()==KeyCode.ENTER)
            submitButton.fire();
    }

    @FXML
    void submit(ActionEvent event) {
        messageLabel.setText(UserController.getUserController().login(usernameField.getText() , passwordField.getText()));
        if(messageLabel.getText().equals("Welcome back")){
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("homePage.fxml"));
            try {
                Scene scene = new Scene(fxmlLoader.load() , 600 , 400 );
                HelloApplication.getStage().setScene(scene);
                HelloApplication.getStage().setTitle("Home");

            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }

    }
    @FXML
    void signup(ActionEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("signUpPage.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load() , 600 , 450 );
            HelloApplication.getStage().setScene(scene);
            HelloApplication.getStage().setTitle("Sign Up");

        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

}
