package com.example.studentmanagement.factory;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;

import java.io.IOException;

public class StudentWindowFactory {

    private static final String BASE = "/com/example/studentmanagement/";

    public static Scene createDashboardScene() throws IOException {
        return load(BASE + "dashboard-view.fxml", 780, 520);
    }

    public static Scene createMainScene() throws IOException {
        return load(BASE + "main-view.fxml", 900, 600);
    }

    public static Scene createFormScene() throws IOException {
        return load(BASE + "form-view.fxml", 480, 380);
    }

    public static Scene createAboutScene() throws IOException {
        return load(BASE + "about-view.fxml", 480, 340);
    }

    private static Scene load(String fxml, double w, double h) throws IOException {
        FXMLLoader loader = new FXMLLoader(StudentWindowFactory.class.getResource(fxml));
        return new Scene(loader.load(), w, h);
    }
}
