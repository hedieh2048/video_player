package com.example.demo1;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    private static Stage stage;

    public static Stage getStage() {
        return stage;
    }

    @Override
    public void start(Stage stage) throws IOException {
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