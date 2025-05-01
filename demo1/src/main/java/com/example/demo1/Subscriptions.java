package com.example.demo1;

import controller.ChannelController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import model.content.Channel;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class Subscriptions implements Initializable {

    @FXML
    private Label channelLabel;

    @FXML
    private VBox channelsVBox;

    @FXML
    private Label homeLabel;

    @FXML
    private Label libraryLabel;

    @FXML
    private Label subscriptionsLabel;

    @FXML
    void goHome(MouseEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("homePage.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load() , 600 , 400 );
            HelloApplication.getStage().setScene(scene);
            HelloApplication.getStage().setTitle("Home");

        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    @FXML
    void goLibrary(MouseEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("library.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load() , 600 , 400 );
            HelloApplication.getStage().setScene(scene);
            HelloApplication.getStage().setTitle("Library");

        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    @FXML
    void showChannel(MouseEvent event) {
        if(HomePage.getUser().getChannel()==null){
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Create Channel");
            stage.setResizable(false);
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("createChannel.fxml"));
            try {
                Scene scene = new Scene(fxmlLoader.load() , 400 , 300 );
                stage.setScene(scene);
                CreateChannel.setStage(stage);
                stage.showAndWait();

            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            String name = CreateChannel.getChannelName();
            String description = CreateChannel.getChannelDescription();
            String cover = CreateChannel.getChannelCover();
            ChannelController.getChannelController().createChannel(name, description, cover);
        }

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("showUserChannel.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load() , 600 , 400 );
            HelloApplication.getStage().setScene(scene);
            HelloApplication.getStage().setTitle(HomePage.getUser().getChannel().getName());

        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }

    }

    @FXML
    void showSubscriptions(MouseEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("subscriptions.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load() , 600 , 400 );
            HelloApplication.getStage().setScene(scene);
            HelloApplication.getStage().setTitle("Subscriptions");

        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        for(Channel channel : HomePage.getUser().getSubscriptions()){
            HBox hBox = new HBox();
            ImageView imageView = new ImageView(new Image(getClass().getResource(channel.getCover()).toExternalForm()));
            imageView.setFitWidth(40);
            imageView.setFitHeight(40);
            Label label = new Label(channel.getName());
            label.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
            hBox.getChildren().addAll(imageView , label);
            HBox.setMargin(label , new Insets(10));
            channelsVBox.getChildren().addAll(hBox , new Separator());
            hBox.setOnMouseClicked(event -> {
                ChannelPage.setChannel(channel);
                ChannelPage.setPreviousScene(HelloApplication.getStage().getScene());
                ChannelPage.setPreviousTitle(HelloApplication.getStage().getTitle());
                FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("channelPage.fxml"));
                try {
                    Scene scene = new Scene(fxmlLoader.load() , 600 , 400 );
                    HelloApplication.getStage().setScene(scene);
                    HelloApplication.getStage().setTitle(channel.getName());

                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            });

        }

    }
}
