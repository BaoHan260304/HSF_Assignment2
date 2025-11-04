package com.quannm.hsf_assignment2.controller;

import com.quannm.hsf_assignment2.entity.Customer;
import com.quannm.hsf_assignment2.service.impl.AuthServiceImpl;
import com.quannm.hsf_assignment2.utils.SceneManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

public class LoginController {

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    @FXML
    private Label successMessageLabel;

    private final AuthServiceImpl authService = new AuthServiceImpl();
    private final SceneManager sceneManager = new SceneManager();

    public void setSuccessMessage(String message) {
        if (message != null) {
            successMessageLabel.setText(message);
        }
    }

    @FXML
    void handleLogin(ActionEvent event) throws IOException {
        String email = emailField.getText();
        String password = passwordField.getText();

        if (email.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Email and password cannot be empty.");
            return;
        }

        Customer customer = authService.login(email, password);

        if (customer == null) {
            errorLabel.setText("Invalid email or password.");
            successMessageLabel.setText(""); // Clear success message on failed login
        } else {
            // Login successful
            errorLabel.setText("");
            String role = customer.getAccount().getRole();

            if ("ADMIN".equalsIgnoreCase(role)) {
                sceneManager.switchToAdminDashboard(event, customer);
            } else {
                sceneManager.switchToCustomerDashboard(event, customer);
            }
        }
    }

    @FXML
    void handleSwitchToRegister(ActionEvent event) throws IOException {
        sceneManager.switchToRegister(event);
    }
}