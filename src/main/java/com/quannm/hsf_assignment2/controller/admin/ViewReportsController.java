package com.quannm.hsf_assignment2.controller.admin;

import com.quannm.hsf_assignment2.model.CarRentalFX;
import com.quannm.hsf_assignment2.service.impl.CarRentalServiceImpl;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class ViewReportsController implements Initializable {

    @FXML
    private DatePicker startDatePicker;
    @FXML
    private DatePicker endDatePicker;
    @FXML
    private TableView<CarRentalFX> reportTableView;
    @FXML
    private TableColumn<CarRentalFX, String> customerColumn;
    @FXML
    private TableColumn<CarRentalFX, String> carColumn;
    @FXML
    private TableColumn<CarRentalFX, LocalDate> pickupDateColumn;
    @FXML
    private TableColumn<CarRentalFX, LocalDate> returnDateColumn;
    @FXML
    private TableColumn<CarRentalFX, Double> priceColumn;
    @FXML
    private TableColumn<CarRentalFX, String> statusColumn;
    @FXML
    private Label statusLabel;

    private final CarRentalServiceImpl rentalService = new CarRentalServiceImpl();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setupTableColumns();
        // Set default dates
        endDatePicker.setValue(LocalDate.now());
        startDatePicker.setValue(LocalDate.now().minusMonths(1));
    }

    private void setupTableColumns() {
        customerColumn.setCellValueFactory(cellData -> cellData.getValue().getCustomer().customerNameProperty());
        carColumn.setCellValueFactory(cellData -> cellData.getValue().getCar().carNameProperty());
        pickupDateColumn.setCellValueFactory(new PropertyValueFactory<>("pickupDate"));
        returnDateColumn.setCellValueFactory(new PropertyValueFactory<>("returnDate"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("rentPrice"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    @FXML
    private void handleGenerateReport() {
        LocalDate startDate = startDatePicker.getValue();
        LocalDate endDate = endDatePicker.getValue();

        if (startDate == null || endDate == null || startDate.isAfter(endDate)) {
            statusLabel.setText("Error: Invalid date range.");
            return;
        }

        ObservableList<CarRentalFX> reportData = rentalService.getRentalReport(startDate, endDate);
        reportTableView.setItems(reportData);
        statusLabel.setText("Report generated. Found " + reportData.size() + " records.");
    }
}