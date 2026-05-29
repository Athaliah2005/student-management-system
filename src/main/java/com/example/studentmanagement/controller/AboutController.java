package com.example.studentmanagement.controller;

import com.example.studentmanagement.factory.StudentWindowFactory;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class AboutController {

    @FXML private Label versionLabel;

    @FXML
    public void initialize() {
        versionLabel.setText("Version 1.0.0");
    }

    @FXML
    private void handleBack(ActionEvent event) throws Exception {
        Stage stage = (Stage) versionLabel.getScene().getWindow();
        stage.setScene(StudentWindowFactory.createDashboardScene());
        stage.setTitle("Student Record Management System");
        stage.setResizable(false);
    }
}
