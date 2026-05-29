package com.example.studentmanagement.app;

import com.example.studentmanagement.factory.StudentWindowFactory;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class StudentApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        Scene scene = StudentWindowFactory.createDashboardScene();
        stage.setTitle("Student Record Management System");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
