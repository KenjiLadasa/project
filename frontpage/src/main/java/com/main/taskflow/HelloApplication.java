package com.main.taskflow; // Ensure this matches your actual package

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("FrontPage.fxml")));
        Scene scene = new Scene(root, 600, 600);
        stage.setScene(scene);
        stage.setTitle("TaskFlow");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
