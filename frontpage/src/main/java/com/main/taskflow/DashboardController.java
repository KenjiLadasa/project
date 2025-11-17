package com.main.taskflow;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

public class DashboardController {

    @FXML
    public void handleHome() {
        System.out.println("Home clicked");
    }

    @FXML
    public void handleInbox() {
        System.out.println("Inbox clicked");
    }

    @FXML
    public void handleNotes() {
        System.out.println("Notes clicked");
    }

    @FXML
    public void handleTodos() {
        System.out.println("To-Dos clicked");
    }

    @FXML
    public void handleSetting() {
        System.out.println("Setting clicked");
    }

    @FXML
    public void openOOP() {
        System.out.println("OOP opened");
    }

    @FXML
    public void openPT() {
        System.out.println("Platform Technologies opened");
    }

    @FXML
    public void openDSA() {
        System.out.println("DSA opened");
    }

    @FXML
    public void openPC() {
        System.out.println("Purposive Communication opened");
    }
}
