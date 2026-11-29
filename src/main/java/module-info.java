module com.example.calculatorapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires eu.hansolo.tilesfx;

    opens com.example.calculatorapp.controller to javafx.fxml;
    exports com.example.calculatorapp;
}