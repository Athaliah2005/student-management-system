module com.example.studentmanagement {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires io.github.cdimascio.dotenv.java;

    opens com.example.studentmanagement.controller to javafx.fxml;
    opens com.example.studentmanagement.model to javafx.base;
    exports com.example.studentmanagement.app;
}
