package com.quannm.hsf_assignment2.controller;

import com.quannm.hsf_assignment2.service.impl.AuthServiceImpl;
import com.quannm.hsf_assignment2.utils.SceneManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.time.LocalDate;

public class RegisterController {

    @FXML
    private TextField fullNameField;
    @FXML
    private TextField emailField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private TextField mobileField;
    @FXML
    private DatePicker birthdayPicker;
    @FXML
    private TextField identityCardField;
    @FXML
    private TextField licenceNumberField;
    @FXML
    private DatePicker licenceDatePicker;
    @FXML
    private Label errorLabel;

    private final AuthServiceImpl authService = new AuthServiceImpl();
    private final SceneManager sceneManager = new SceneManager();

    @FXML
    void handleRegister(ActionEvent event) throws IOException {
        String fullName = fullNameField.getText();
        String email = emailField.getText();
        String password = passwordField.getText();
        String mobile = mobileField.getText();
        LocalDate birthday = birthdayPicker.getValue();
        String identityCard = identityCardField.getText();
        String licenceNumber = licenceNumberField.getText();
        LocalDate licenceDate = licenceDatePicker.getValue();

        // --- Validation (Cơ bản) ---
        if (fullName.isBlank()
                || email.isBlank()
                || password.isBlank()
                || mobile.isBlank()
                || birthday == null
                || identityCard.isBlank()
                || licenceNumber.isBlank()
                || licenceDate == null) {
            errorLabel.setText("Please fill in all required fields.");
            return;
        }

        try {
            authService.registerCustomer(fullName, email, password, mobile, birthday, identityCard, licenceNumber, licenceDate);
            // Đăng ký thành công, chuyển về màn hình đăng nhập với thông báo
            sceneManager.switchToLogin(event, "Registration successful! Please login.");
        } catch (IllegalStateException e) {
            // Hiển thị lỗi nếu email đã tồn tại
            errorLabel.setText(e.getMessage());
        } catch (Exception e) {
            errorLabel.setText("An unexpected error occurred. Please try again.");
            e.printStackTrace();
        }
    }

    @FXML
    void handleSwitchToLogin(ActionEvent event) {
        try {
            sceneManager.switchToLogin(event, null);
        } catch (IOException e) {
            e.printStackTrace();
            errorLabel.setText("Error: Could not load login screen.");
        }
    }
}