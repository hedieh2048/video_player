package com.example.demo1;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import model.account.User;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class Library implements Initializable {
    static private User user;

    public static void setUser(User user) {
        Library.user = user;
    }
    @FXML
    private Label channelLabel;

    @FXML
    private Button createPlaylistButton;

    @FXML
    private Label emailLabel;

    @FXML
    private Button getPremiumButton;

    @FXML
    private Label homeLabel;

    @FXML
    private Label libraryLabel;

    @FXML
    private Button logoutButton;

    @FXML
    private Label nameLabel;

    @FXML
    private Label passwordLabel;

    @FXML
    private Label phoneLabel;

    @FXML
    private HBox playlistsHBox;

    @FXML
    private ImageView profileImageView;

    @FXML
    private Label subscriptionsLabel;

    @FXML
    private Label usernameLabel;

    @FXML
    void createPlaylist(ActionEvent event) {

    }

    @FXML
    void getPremium(ActionEvent event) {

    }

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
    void logout(ActionEvent event) {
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
    void showChannel(MouseEvent event) {

    }

    @FXML
    void showSubscriptions(MouseEvent event) {

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        profileImageView.setImage(new Image(getClass().getResource(user.getProfileCover()).toExternalForm()));
        nameLabel.setText(user.getFullName());
        usernameLabel.setText(user.getUsername());
        passwordLabel.setText("Password: " + user.getPassword());
        emailLabel.setText("Email: " + user.getEmail());
        phoneLabel.setText("Phone: " + user.getPhoneNumber());
    }
}
