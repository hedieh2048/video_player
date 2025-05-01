package com.example.demo1;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.Database;
import model.account.Admin;
import model.account.NormalUser;
import model.account.User;
import model.content.*;
import model.content.Category;

import java.io.IOException;

public class HelloApplication extends Application {
    private static Stage stage;

    public static Stage getStage() {
        return stage;
    }

    @Override
    public void start(Stage stage) throws IOException {
        Admin.getAdmin("Admin" , "123" , "Admin Admin" , "admin@gmail.com" , "09123456789" , "/com/example/demo1/profile-pics/profile3.jpg");
        NormalUser user = new NormalUser("l" , "l" , "l" , "lklk@gmail.com" , "09123456789" , "/com/example/demo1/profile-pics/profile1.jpg");
        new NormalVideo("name" , false , "description" , 5 , Category.MUSIC , "src/main/resources/com/example/demo1/videos/vid1.mp4" , "/com/example/demo1/video-covers/cover1.png" , "sub" , VideoQuality.LOW , VideoFormat.MP4 , user);
        HelloApplication.stage=stage;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("LoginPage.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load() , 600 , 400 );
            stage.setScene(scene);
            stage.setResizable(false);
            stage.setTitle("Login");

        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}