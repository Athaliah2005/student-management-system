package com.example.studentmanagement.controller;

import com.example.studentmanagement.factory.StudentWindowFactory;
import com.example.studentmanagement.repository.StudentRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class DashboardController {

    @FXML private Label totalLabel;
    @FXML private Label firstYearLabel;
    @FXML private Label secondYearLabel;
    @FXML private Label thirdYearLabel;
    @FXML private Label fourthYearLabel;

    private final StudentRepository repo = new StudentRepository();

    @FXML
    public void initialize() {
        loadStats();
    }

    private void loadStats() {
        try {
            totalLabel.setText(String.valueOf(repo.countAll()));
            firstYearLabel.setText(String.valueOf(repo.countByYearLevel("1st Year")));
            secondYearLabel.setText(String.valueOf(repo.countByYearLevel("2nd Year")));
            thirdYearLabel.setText(String.valueOf(repo.countByYearLevel("3rd Year")));
            fourthYearLabel.setText(String.valueOf(repo.countByYearLevel("4th Year")));
        } catch (Exception e) {
            totalLabel.setText("—");
        }
    }

    @FXML
    private void handleGoStudents(ActionEvent event) throws Exception {
        Stage stage = (Stage) totalLabel.getScene().getWindow();
        stage.setScene(StudentWindowFactory.createMainScene());
        stage.setTitle("Student Record Management System — Students");
        stage.setResizable(true);
    }

    @FXML
    private void handleGoAbout(ActionEvent event) throws Exception {
        Stage stage = (Stage) totalLabel.getScene().getWindow();
        stage.setScene(StudentWindowFactory.createAboutScene());
        stage.setTitle("Student Record Management System — About");
        stage.setResizable(false);
    }

    @FXML
    private void handleExit(ActionEvent event) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Are you sure you want to exit?", ButtonType.YES, ButtonType.NO);
        confirm.setTitle("Exit");
        confirm.setHeaderText(null);
        confirm.showAndWait().ifPresent(btn -> {
            if (btn == ButtonType.YES) System.exit(0);
        });
    }
}
