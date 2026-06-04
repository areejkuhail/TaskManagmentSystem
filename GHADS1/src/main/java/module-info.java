module com.task.ghads1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;
    requires java.base;

    opens com.task.ghads1 to javafx.fxml;
    opens com.task.ghads1.controller to javafx.fxml;

    exports com.task.ghads1;
    exports com.task.ghads1.model;
    exports com.task.ghads1.dao;
    exports com.task.ghads1.controller;
    exports com.task.ghads1.util;
}