/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.task.ghads1.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;

/**
 * FXML Controller class
 *
 * @author SAMSUNG
 */


import com.task.ghads1.dao.UserDAO;
import com.task.ghads1.model.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    private UserDAO userDAO = new UserDAO();

    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            showError("Please enter username and password.");
            return;
        }

        User user = userDAO.login(username, password);

        if (user == null) {
            showError("Invalid username or password.");
            return;
        }

        try {
    String fxml = user.getRole().equals("ADMIN") ? "/fxml/AdminDashboard.fxml" : "/fxml/CoordinatorDashboard.fxml";
    FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
    Parent root = loader.load();

  if (user.getRole().equals("COORDINATOR")) {
    CoordinatorDashboardController ctrl = loader.getController();
    ctrl.setUser(user);
}

    Stage stage = (Stage) usernameField.getScene().getWindow();
    stage.setScene(new Scene(root));
    stage.setTitle("GHADS - " + user.getRole());
    stage.show();
} catch (Exception e) {
    showError("Error loading dashboard: " + e.getMessage());

        }
    }

    private void showError(String msg) {
        errorLabel.setText(msg);
        errorLabel.setVisible(true);
    }
}