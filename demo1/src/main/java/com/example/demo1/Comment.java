package com.example.demo1;

import controller.UserController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.content.Content;

import java.net.URL;
import java.util.ResourceBundle;

public class Comment implements Initializable {
    private static Content content;

    public static void setContent(Content content) {
        Comment.content = content;
    }

    @FXML
    private TextField commentField;

    @FXML
    private VBox commentVBox;

    @FXML
    void addComment(ActionEvent event) {
        UserController.getUserController().addComment(content, commentField.getText());
        HBox hBox = new HBox();
        ImageView imageView = new ImageView(new Image(getClass().getResource(HomePage.getUser().getProfileCover()).toExternalForm()));
        imageView.setFitWidth(40);
        imageView.setFitHeight(40);
        Label label = new Label(content.getComments().getLast().getText());
        hBox.getChildren().addAll(imageView , label);
        HBox.setMargin(label , new Insets(10));
        commentVBox.getChildren().addAll(hBox , new Separator());

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        for(model.Comment comment : content.getComments()){
            HBox hBox = new HBox();
            ImageView imageView = new ImageView(new Image(getClass().getResource(comment.getSender().getProfileCover()).toExternalForm()));
            imageView.setFitWidth(40);
            imageView.setFitHeight(40);
            Label label = new Label(comment.getText());
            hBox.getChildren().addAll(imageView , label);
            HBox.setMargin(label , new Insets(10));
            commentVBox.getChildren().addAll(hBox , new Separator());

        }
    }
}
