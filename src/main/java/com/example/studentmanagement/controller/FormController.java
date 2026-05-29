package com.example.studentmanagement.controller;

import com.example.studentmanagement.factory.StudentWindowFactory;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.model.YearLevel;
import com.example.studentmanagement.repository.StudentRepository;
import com.example.studentmanagement.util.StudentHolder;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class FormController {

    @FXML private Label            formTitleLabel;
    @FXML private TextField        txtName;
    @FXML private TextField        txtCourse;
    @FXML private ChoiceBox<YearLevel> cbYear;
    @FXML private Label            lblStatus;

    private final StudentRepository repo = new StudentRepository();
    private final StudentHolder     holder = StudentHolder.getInstance();

    @FXML
    public void initialize() {
        cbYear.getItems().setAll(YearLevel.values());

        // If editing, pre-fill the form
        if (holder.isEditing()) {
            Student s = holder.getStudent();
            formTitleLabel.setText("Edit Student");
            txtName.setText(s.getName());
            txtCourse.setText(s.getCourse());
            cbYear.setValue(YearLevel.fromString(s.getYearLevel()));
        } else {
            formTitleLabel.setText("Add New Student");
        }
    }

    @FXML
    private void handleSave(ActionEvent event) {
        String name   = txtName.getText().trim();
        String course = txtCourse.getText().trim();
        YearLevel year = cbYear.getValue();

        if (name.isEmpty()) {
            showStatus("Name cannot be empty.", true);
            txtName.requestFocus();
            return;
        }
        if (course.isEmpty()) {
            showStatus("Course cannot be empty.", true);
            txtCourse.requestFocus();
            return;
        }
        if (year == null) {
            showStatus("Please select a year level.", true);
            return;
        }

        try {
            if (holder.isEditing()) {
                repo.update(holder.getStudent().getId(), name, course, year.toString());
                showStatus("Student updated successfully.", false);
            } else {
                repo.insert(name, course, year.toString());
                showStatus("Student added successfully.", false);
            }
            holder.clear();
            goBack();
        } catch (Exception e) {
            showStatus("Error: " + e.getMessage(), true);
        }
    }

    @FXML
    private void handleCancel(ActionEvent event) throws Exception {
        holder.clear();
        goBack();
    }

    private void goBack() throws Exception {
        Stage stage = (Stage) txtName.getScene().getWindow();
        stage.setScene(StudentWindowFactory.createMainScene());
        stage.setTitle("Student Record Management System — Students");
        stage.setResizable(true);
    }

    private void showStatus(String message, boolean isError) {
        lblStatus.setText(message);
        lblStatus.setStyle(isError
                ? "-fx-text-fill: #e74c3c; -fx-font-weight: bold;"
                : "-fx-text-fill: #27ae60; -fx-font-weight: bold;");
    }
}
