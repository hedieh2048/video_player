package com.example.demo1;

import controller.UserController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.content.Content;

public class Report {
    private static Content content;

    public static void setContent(Content content) {
        Report.content = content;
    }
    private static Stage stage;

    public static void setStage(Stage stage) {
        Report.stage = stage;
    }

    @FXML
    private TextField explanationField;

    @FXML
    private Button submitButton;

    @FXML
    void submit(ActionEvent event) {
        UserController.getUserController().report(content , explanationField.getText());
        stage.close();
    }

}
