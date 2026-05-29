package com.example.studentmanagement.controller;

import com.example.studentmanagement.factory.StudentWindowFactory;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.model.YearLevel;
import com.example.studentmanagement.repository.StudentRepository;
import com.example.studentmanagement.util.StudentHolder;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.sql.SQLException;

public class StudentController {

    // ── Input fields ──────────────────────────────────────────────────────────
    @FXML private TextField              txtSearch;

    // ── TableView & columns ───────────────────────────────────────────────────
    @FXML private TableView<Student>             table;
    @FXML private TableColumn<Student, Integer>  colId;
    @FXML private TableColumn<Student, String>   colName;
    @FXML private TableColumn<Student, String>   colCourse;
    @FXML private TableColumn<Student, String>   colYear;

    // ── Status label ──────────────────────────────────────────────────────────
    @FXML private Label lblStatus;

    // ── Internal state ────────────────────────────────────────────────────────
    private final ObservableList<Student> studentList = FXCollections.observableArrayList();
    private final StudentRepository       repo        = new StudentRepository();
    private final StudentHolder           holder      = StudentHolder.getInstance();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(data     -> data.getValue().idProperty().asObject());
        colName.setCellValueFactory(data   -> data.getValue().nameProperty());
        colCourse.setCellValueFactory(data -> data.getValue().courseProperty());
        colYear.setCellValueFactory(data   -> data.getValue().yearLevelProperty());

        table.setItems(studentList);
        loadData();
    }

    // ── ADD — opens form scene ────────────────────────────────────────────────

    @FXML
    private void handleAdd(ActionEvent event) throws Exception {
        holder.clear(); // no student = add mode
        Stage stage = (Stage) table.getScene().getWindow();
        stage.setScene(StudentWindowFactory.createFormScene());
        stage.setTitle("Student Record Management System — Add Student");
        stage.setResizable(false);
    }

    // ── EDIT — opens form scene with selected student ─────────────────────────

    @FXML
    private void handleEdit(ActionEvent event) throws Exception {
        Student selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showStatus("Please select a row to edit.", true);
            return;
        }
        holder.setStudent(selected); // edit mode
        Stage stage = (Stage) table.getScene().getWindow();
        stage.setScene(StudentWindowFactory.createFormScene());
        stage.setTitle("Student Record Management System — Edit Student");
        stage.setResizable(false);
    }

    // ── DELETE ────────────────────────────────────────────────────────────────

    @FXML
    private void handleDelete(ActionEvent event) {
        Student selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showStatus("Please select a row to delete.", true);
            return;
        }
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete \"" + selected.getName() + "\"?",
                ButtonType.YES, ButtonType.NO);
        confirm.setTitle("Confirm Delete");
        confirm.setHeaderText(null);
        confirm.showAndWait().ifPresent(btn -> {
            if (btn == ButtonType.YES) {
                try {
                    repo.delete(selected.getId());
                    showStatus("Student deleted successfully.", false);
                    loadData();
                } catch (SQLException e) {
                    showStatus("Delete failed: " + e.getMessage(), true);
                }
            }
        });
    }

    // ── SEARCH ────────────────────────────────────────────────────────────────

    @FXML
    private void handleSearch(ActionEvent event) {
        String keyword = txtSearch.getText().trim();
        if (keyword.isEmpty()) {
            loadData();
            return;
        }
        try {
            studentList.setAll(repo.search(keyword));
            showStatus("Found " + studentList.size() + " result(s).", false);
        } catch (SQLException e) {
            showStatus("Search failed: " + e.getMessage(), true);
        }
    }

    @FXML
    private void handleClearSearch(ActionEvent event) {
        txtSearch.clear();
        loadData();
    }

    // ── NAVIGATION ────────────────────────────────────────────────────────────

    @FXML
    private void handleBackToDashboard(ActionEvent event) throws Exception {
        Stage stage = (Stage) table.getScene().getWindow();
        stage.setScene(StudentWindowFactory.createDashboardScene());
        stage.setTitle("Student Record Management System");
        stage.setResizable(false);
    }

    // ── HELPERS ───────────────────────────────────────────────────────────────

    private void loadData() {
        try {
            studentList.setAll(repo.findAll());
            table.setItems(studentList);
        } catch (SQLException e) {
            showStatus("Load failed: " + e.getMessage(), true);
        }
    }

    private void showStatus(String message, boolean isError) {
        if (lblStatus != null) {
            lblStatus.setText(message);
            lblStatus.setStyle(isError
                    ? "-fx-text-fill: #e74c3c; -fx-font-weight: bold;"
                    : "-fx-text-fill: #27ae60; -fx-font-weight: bold;");
        }
    }
}
