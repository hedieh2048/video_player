package com.example.demo1;

import controller.ChannelController;
import controller.UserController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import model.Database;
import model.account.User;
import model.content.Category;
import model.content.Content;
import model.content.Video;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class HomePage implements Initializable {
    static private User user;

    public static void setUser(User user) {
        HomePage.user = user;
    }

    public static User getUser() {
        return user;
    }

    @FXML
    private Label channelLabel;

    @FXML
    private Label contentChannelLabel;

    @FXML
    private VBox contentsVBox;

    @FXML
    private Label homeLabel;

    @FXML
    private Label libraryLabel;

    @FXML
    private Button loginButton;

    @FXML
    private TextField searchBar;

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
    void login(ActionEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("LoginPage.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load() , 600 , 400 );
            HelloApplication.getStage().setScene(scene);
            HelloApplication.getStage().setTitle("Login");

        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }

    }

    @FXML
    void playContent(MouseEvent event) {


    }

    @FXML
    void search(ActionEvent event) {

    }

    @FXML
    void showChannel(MouseEvent event) {
        if(user.getChannel()==null){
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
            HelloApplication.getStage().setTitle(user.getChannel().getName());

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
        int i=0;
        for (Category category : user.getFavoriteCategories()){
            for (Content content : Database.getDatabase().getContents()){
                if(content.getCategory().equals(category)){
                    HBox hBox = (HBox) contentsVBox.getChildren().get(i++);
                    ImageView imageView = (ImageView) hBox.getChildren().getFirst();
                    VBox vBox = (VBox) hBox.getChildren().get(1);
                    Label nameLabel = (Label) vBox.getChildren().get(0);
                    Label channelLabel = (Label) vBox.getChildren().get(1);
                    Label viewsLabel = (Label) vBox.getChildren().get(2);

                    imageView.setImage(new Image(getClass().getResource(content.getCover()).toExternalForm()));
                    nameLabel.setText(content.getName());
                    channelLabel.setText(content.getPublisher().getChannel().getName());
                    viewsLabel.setText(content.getViews() + " views");

                    hBox.setOnMouseClicked(event -> {
                        UserController.getUserController().play(content);
                        if(content instanceof Video){
                            PlayVideo.setVideo((Video) content);
                            PlayVideo.setPreviousScene(HelloApplication.getStage().getScene());
                            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("playVideo.fxml"));
                            try {
                                Scene scene = new Scene(fxmlLoader.load() , 600 , 400 );
                                HelloApplication.getStage().setScene(scene);
                                HelloApplication.getStage().setTitle("Video");

                            } catch (IOException ex) {
                                throw new RuntimeException(ex);
                            }
                        }
                    });

                }

            }
        }
    }
}
