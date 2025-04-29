package com.example.demo1;

import controller.ChannelController;
import controller.UserController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.Database;
import model.account.User;
import model.content.Category;
import model.content.Content;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class HomePage implements Initializable {
    static private User user;

    public static void setUser(User user) {
        HomePage.user = user;
        Library.setUser(user);
    }

    @FXML
    private Label channelLabel;

    @FXML
    private Label contentChannelLabel;

    @FXML
    private Label contentChannelLabel1;

    @FXML
    private Label contentChannelLabel2;

    @FXML
    private Label contentChannelLabel3;

    @FXML
    private Label contentChannelLabel4;

    @FXML
    private Label contentChannelLabel5;

    @FXML
    private Label contentChannelLabel6;

    @FXML
    private Label contentChannelLabel7;

    @FXML
    private Label contentChannelLabel8;

    @FXML
    private Label contentChannelLabel9;

    @FXML
    private HBox contentHbox;

    @FXML
    private HBox contentHbox1;

    @FXML
    private HBox contentHbox2;

    @FXML
    private HBox contentHbox3;

    @FXML
    private HBox contentHbox4;

    @FXML
    private HBox contentHbox5;

    @FXML
    private HBox contentHbox6;

    @FXML
    private HBox contentHbox7;

    @FXML
    private HBox contentHbox8;

    @FXML
    private HBox contentHbox9;

    @FXML
    private Label contentNameLabel;

    @FXML
    private Label contentNameLabel1;

    @FXML
    private Label contentNameLabel2;

    @FXML
    private Label contentNameLabel3;

    @FXML
    private Label contentNameLabel4;

    @FXML
    private Label contentNameLabel5;

    @FXML
    private Label contentNameLabel6;

    @FXML
    private Label contentNameLabel7;

    @FXML
    private Label contentNameLabel8;

    @FXML
    private Label contentNameLabel9;

    @FXML
    private Label contentViewsLabel;

    @FXML
    private Label contentViewsLabel1;

    @FXML
    private Label contentViewsLabel2;

    @FXML
    private Label contentViewsLabel3;

    @FXML
    private Label contentViewsLabel4;

    @FXML
    private Label contentViewsLabel5;

    @FXML
    private Label contentViewsLabel6;

    @FXML
    private Label contentViewsLabel7;

    @FXML
    private Label contentViewsLabel8;

    @FXML
    private Label contentViewsLabel9;

    @FXML
    private VBox contentsVBox;

    @FXML
    private ImageView coverView;

    @FXML
    private ImageView coverView1;

    @FXML
    private ImageView coverView2;

    @FXML
    private ImageView coverView3;

    @FXML
    private ImageView coverView4;

    @FXML
    private ImageView coverView5;

    @FXML
    private ImageView coverView6;

    @FXML
    private ImageView coverView7;

    @FXML
    private ImageView coverView8;

    @FXML
    private ImageView coverView9;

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

            //ChannelController.getChannelController().createChannel();
        }

    }

    @FXML
    void showSubscriptions(MouseEvent event) {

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

                }

            }
        }
    }
}
