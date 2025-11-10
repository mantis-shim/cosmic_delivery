package com.example.cosmic_delivery;

import com.example.cosmic_delivery.fxControllers.GameUI;
import com.example.cosmic_delivery.models.Planet;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("GameUI.fxml"));
        Parent parent = fxmlLoader.load();
        GameUI gameUI = fxmlLoader.getController();
        gameUI.reloadTableData();
        Scene scene = new Scene(parent);
        stage.setTitle("Space delivery");
        stage.setScene(scene);
        stage.show();
    }
}
