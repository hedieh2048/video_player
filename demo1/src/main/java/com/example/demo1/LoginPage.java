package com.example.demo1;


import controller.UserController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;

public class LoginPage {

    @FXML
    private TextField passwordField;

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
        UserController.getUserController().login(usernameField.getText() , passwordField.getText());
    }

}
