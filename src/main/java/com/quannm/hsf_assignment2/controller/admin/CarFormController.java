package com.quannm.hsf_assignment2.controller.admin;

import com.quannm.hsf_assignment2.model.CarFX;
import com.quannm.hsf_assignment2.model.CarProducerFX;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.time.LocalDate;

public class CarFormController {

    @FXML private Label titleLabel;
    @FXML private TextField carNameField;
    @FXML private TextField modelYearField;
    @FXML private TextField colorField;
    @FXML private TextField capacityField;
    @FXML private TextArea descriptionArea;
    @FXML private DatePicker importDatePicker;
    @FXML private TextField rentPriceField;
    @FXML private ComboBox<String> statusComboBox;
    @FXML private ComboBox<CarProducerFX> producerComboBox;
    @FXML private Label errorLabel;

    private CarFX car;
    private boolean isEditMode = false;
    private boolean saved = false;

    @FXML
    public void initialize() {
        statusComboBox.setItems(FXCollections.observableArrayList("Available", "Rented", "Maintenance"));
    }

    public void setCar(CarFX car, ObservableList<CarProducerFX> producers) {
        this.producerComboBox.setItems(producers);

        if (car == null) {
            // Add mode
            this.isEditMode = false;
            this.car = new CarFX(null, "", 0, "", 0, "", LocalDate.now(), 0.0, "Available", null);
            titleLabel.setText("Add New Car");
        } else {
            // Edit mode
            this.isEditMode = true;
            this.car = car;
            titleLabel.setText("Edit Car");
            populateForm();
        }
    }

    private void populateForm() {
        carNameField.setText(car.getCarName());
        modelYearField.setText(String.valueOf(car.getCarModelYear()));
        colorField.setText(car.getColor());
        capacityField.setText(String.valueOf(car.getCapacity()));
        descriptionArea.setText(car.getDescription());
        importDatePicker.setValue(car.getImportDate());
        rentPriceField.setText(String.valueOf(car.getRentPrice()));
        statusComboBox.setValue(car.getStatus());
        producerComboBox.setValue(car.getProducer());
    }

    @FXML
    private void handleSave() {
        if (isFormValid()) {
            car.setCarName(carNameField.getText());
            car.setCarModelYear(Integer.parseInt(modelYearField.getText()));
            car.setColor(colorField.getText());
            car.setCapacity(Integer.parseInt(capacityField.getText()));
            car.setDescription(descriptionArea.getText());
            car.setImportDate(importDatePicker.getValue());
            car.setRentPrice(Double.parseDouble(rentPriceField.getText()));
            car.setStatus(statusComboBox.getValue());
            car.setProducer(producerComboBox.getValue());

            saved = true;
            handleCancel(); // Close the window
        }
    }

    private boolean isFormValid() {
        // Basic validation, can be improved
        if (carNameField.getText().isBlank() || modelYearField.getText().isBlank() || rentPriceField.getText().isBlank() || producerComboBox.getValue() == null) {
            errorLabel.setText("Please fill in all required fields.");
            return false;
        }
        try {
            Integer.parseInt(modelYearField.getText());
            Integer.parseInt(capacityField.getText());
            Double.parseDouble(rentPriceField.getText());
        } catch (NumberFormatException e) {
            errorLabel.setText("Year, Capacity, and Price must be valid numbers.");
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

    public CarFX getCar() {
        return car;
    }
}