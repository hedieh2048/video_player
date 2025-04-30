package com.example.demo1;

import controller.UserController;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import model.account.SubscriptionPlans;

public class GetPremiumPage {

    private static Stage stage;

    public static void setStage(Stage stage) {
        GetPremiumPage.stage = stage;
    }

    private static String message;

    public static String getMessage() {
        return message;
    }

    @FXML
    private Label bronzeLabel;

    @FXML
    private Label goldLabel;

    @FXML
    private Label silverLabel;

    @FXML
    void getBronze(MouseEvent event) {
        message = UserController.getUserController().getPremium(SubscriptionPlans.BRONZE);
        stage.close();
    }

    @FXML
    void getGold(MouseEvent event) {
        message = UserController.getUserController().getPremium(SubscriptionPlans.SLIVER);
        stage.close();
    }

    @FXML
    void getSilver(MouseEvent event) {
        message = UserController.getUserController().getPremium(SubscriptionPlans.GOLD);
        stage.close();
    }

}
