package com.quannm.hsf_assignment2.controller.customer;

import com.quannm.hsf_assignment2.entity.Customer;
import com.quannm.hsf_assignment2.model.CarRentalFX;
import com.quannm.hsf_assignment2.service.impl.CarRentalServiceImpl;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class RentalHistoryController implements Initializable {

    @FXML
    private TableView<CarRentalFX> historyTableView;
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

    private Customer currentUser;
    private final CarRentalServiceImpl rentalService = new CarRentalServiceImpl();

    public void initData(Customer customer) {
        this.currentUser = customer;
        loadTableData();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setupTableColumns();
    }

    private void setupTableColumns() {
        carColumn.setCellValueFactory(cellData -> cellData.getValue().getCar().carNameProperty());
        pickupDateColumn.setCellValueFactory(new PropertyValueFactory<>("pickupDate"));
        returnDateColumn.setCellValueFactory(new PropertyValueFactory<>("returnDate"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("rentPrice"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    private void loadTableData() {
        ObservableList<CarRentalFX> history = rentalService.getRentalHistoryForCustomer(currentUser.getId());
        historyTableView.setItems(history);
        statusLabel.setText("Found " + history.size() + " rental records.");
    }
}