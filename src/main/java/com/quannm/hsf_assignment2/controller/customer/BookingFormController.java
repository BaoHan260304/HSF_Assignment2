package com.quannm.hsf_assignment2.controller.customer;

import com.quannm.hsf_assignment2.entity.Customer;
import com.quannm.hsf_assignment2.model.CarFX;
import com.quannm.hsf_assignment2.service.impl.CarRentalServiceImpl;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BookingFormController {

    @FXML private Label titleLabel;
    @FXML private DatePicker pickupDatePicker;
    @FXML private DatePicker returnDatePicker;
    @FXML private Label priceLabel;
    @FXML private Label errorLabel;

    private CarFX car;
    private Customer customer;
    private boolean bookingSuccessful = false;

    private final CarRentalServiceImpl carRentalService = new CarRentalServiceImpl();

    @FXML
    public void initialize() {
        // Tự động tính giá tiền khi ngày thay đổi
        priceLabel.textProperty().bind(
                Bindings.createStringBinding(() -> {
                    LocalDate pickup = pickupDatePicker.getValue();
                    LocalDate returnD = returnDatePicker.getValue();
                    if (pickup != null && returnD != null && !pickup.isAfter(returnD)) {
                        long days = ChronoUnit.DAYS.between(pickup, returnD) + 1;
                        double totalPrice = days * car.getRentPrice();
                        return String.format("Total Price: %,.2f", totalPrice);
                    }
                    return "Total Price: 0.0";
                }, pickupDatePicker.valueProperty(), returnDatePicker.valueProperty())
        );
    }

    public void initData(CarFX car, Customer customer) {
        this.car = car;
        this.customer = customer;
        titleLabel.setText("Book Car: " + car.getCarName());
        pickupDatePicker.setValue(LocalDate.now());
    }

    @FXML
    private void handleBookingRequest() {
        LocalDate pickupDate = pickupDatePicker.getValue();
        LocalDate returnDate = returnDatePicker.getValue();

        if (!isFormValid(pickupDate, returnDate)) {
            return;
        }

        try {
            carRentalService.createRental(customer.getId(), car.getId(), pickupDate, returnDate);
            bookingSuccessful = true;
            handleCancel(); // Close window on success
        } catch (Exception e) {
            errorLabel.setText("Error creating booking: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private boolean isFormValid(LocalDate pickupDate, LocalDate returnDate) {
        if (pickupDate == null || returnDate == null) {
            errorLabel.setText("Please select both pickup and return dates.");
            return false;
        }
        if (pickupDate.isBefore(LocalDate.now())) {
            errorLabel.setText("Pickup date cannot be in the past.");
            return false;
        }
        if (pickupDate.isAfter(returnDate)) {
            errorLabel.setText("Return date must be after pickup date.");
            return false;
        }
        return true;
    }

    @FXML
    private void handleCancel() {
        Stage stage = (Stage) titleLabel.getScene().getWindow();
        stage.close();
    }

    public boolean isBookingSuccessful() {
        return bookingSuccessful;
    }
}