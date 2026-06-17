package com.example.demo1;

import controller.UserController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.paint.Color;
import javafx.scene.layout.GridPane;

import java.io.IOException;

public class Category {
    private int selectedCategoriesCount=0;

    @FXML
    private GridPane gridPane;

    @FXML
    private Label messageLabel;

    @FXML
    private Label gameLabel;

    @FXML
    private Label historyLabel;

    @FXML
    private Label liveLabel;

    @FXML
    private Label musicLabel;

    @FXML
    private Label newsLabel;

    @FXML
    private Label podcastLabel;

    @FXML
    private Label societyLabel;


    @FXML
    private Button submitButton;

    @FXML
    void selectGame(MouseEvent event) {
        select(gameLabel);
    }

    @FXML
    void selectHistory(MouseEvent event) {
        select(historyLabel);
    }

    @FXML
    void selectLive(MouseEvent event) {
        select(liveLabel);
    }

    @FXML
    void selectMusic(MouseEvent event) {
        select(musicLabel);
    }

    @FXML
    void selectNews(MouseEvent event) {
        select(newsLabel);
    }

    @FXML
    void selectPodcast(MouseEvent event) {
        select(podcastLabel);
    }

    @FXML
    void selectSociety(MouseEvent event) {
        select(societyLabel);
    }

    @FXML
    void submit(ActionEvent event) {
        for(Node node : gridPane.getChildren()){
            if(node instanceof Label){
            Label label = (Label) node;
            if(label.getBackground().getFills().getFirst().getFill().equals(Color.LIGHTBLUE))
                messageLabel.setText(UserController.getUserController().addFavoriteCategory(label.getText()));
            }
        }
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("LoginPage.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load() , 600 , 400 );
            HelloApplication.getStage().setScene(scene);
            HelloApplication.getStage().setTitle("Login");

        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }


    void select(Label label){
        messageLabel.setText("");
        if (label.getBackground().getFills().getFirst().getFill().equals(Color.LIGHTBLUE)) {
            label.setBackground(new Background(new BackgroundFill(Color.WHITE, null, null)));
            selectedCategoriesCount--;
        }
        else if(selectedCategoriesCount<4){
            label.setBackground(new Background(new BackgroundFill(Color.LIGHTBLUE, null, null)));
            selectedCategoriesCount++;
        }
        else{
            messageLabel.setText("You can't choose more than 4 categories");
        }
    }

}
