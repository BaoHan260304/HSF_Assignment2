package com.quannm.hsf_assignment2.controller.admin;

import com.quannm.hsf_assignment2.model.CustomerFX;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class CustomerFormController {

    @FXML private Label titleLabel;
    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private TextField mobileField;
    @FXML private DatePicker birthdayPicker;
    @FXML private TextField identityCardField;
    @FXML private TextField licenceNumberField;
    @FXML private Label errorLabel;

    private CustomerFX customer;
    private boolean saved = false;

    public void setCustomer(CustomerFX customer) {
        this.customer = customer;
        populateForm();
    }

    private void populateForm() {
        titleLabel.setText("Edit Customer: " + customer.getCustomerName());
        nameField.setText(customer.getCustomerName());
        emailField.setText(customer.getEmail());
        mobileField.setText(customer.getMobile());
        birthdayPicker.setValue(customer.getBirthday());
        identityCardField.setText(customer.getIdentityCard());

        // Assuming licenceNumber is not in CustomerFX yet, we can add it
        // For now, let's leave it blank or get it from the entity if needed.
        // licenceNumberField.setText(...);
    }

    @FXML
    private void handleSave() {
        if (isFormValid()) {
            customer.setCustomerName(nameField.getText());
            customer.setMobile(mobileField.getText());
            customer.setBirthday(birthdayPicker.getValue());
            customer.setIdentityCard(identityCardField.getText());
            // customer.setLicenceNumber(licenceNumberField.getText());

            saved = true;
            handleCancel(); // Close the window
        }
    }

    private boolean isFormValid() {
        if (nameField.getText().isBlank() || mobileField.getText().isBlank() || birthdayPicker.getValue() == null) {
            errorLabel.setText("Please fill in all required fields.");
            return false;
        }
        return true;
    }

    @FXML
    private void handleCancel() {
        Stage stage = (Stage) titleLabel.getScene().getWindow();
        stage.close();
    }

    public boolean isSaved() {
        return saved;
    }

    public CustomerFX getCustomer() {
        return customer;
    }
}