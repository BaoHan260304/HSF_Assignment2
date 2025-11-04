package com.quannm.hsf_assignment2.controller.admin;

import com.quannm.hsf_assignment2.model.CarProducerFX;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ProducerFormController {

    @FXML private Label titleLabel;
    @FXML private TextField nameField;
    @FXML private TextField addressField;
    @FXML private TextField countryField;
    @FXML private Label errorLabel;

    private CarProducerFX producer;
    private boolean saved = false;

    public void setProducer(CarProducerFX producer) {
        if (producer == null) {
            // Add mode
            this.producer = new CarProducerFX(null, "", "", "");
            titleLabel.setText("Add New Producer");
        } else {
            // Edit mode
            this.producer = producer;
            titleLabel.setText("Edit Producer");
            populateForm();
        }
    }

    private void populateForm() {
        nameField.setText(producer.getProducerName());
        addressField.setText(producer.getAddress());
        countryField.setText(producer.getCountry());
    }

    @FXML
    private void handleSave() {
        if (isFormValid()) {
            producer.setProducerName(nameField.getText());
            producer.setAddress(addressField.getText());
            producer.setCountry(countryField.getText());

            saved = true;
            handleCancel(); // Close the window
        }
    }

    private boolean isFormValid() {
        if (nameField.getText().isBlank() || addressField.getText().isBlank() || countryField.getText().isBlank()) {
            errorLabel.setText("Please fill in all fields.");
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

    public CarProducerFX getProducer() {
        return producer;
    }
}