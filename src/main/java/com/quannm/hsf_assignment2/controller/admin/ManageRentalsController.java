package com.quannm.hsf_assignment2.controller.admin;

import com.quannm.hsf_assignment2.enums.CarRentalStatus;
import com.quannm.hsf_assignment2.model.CarRentalFX;
import com.quannm.hsf_assignment2.service.impl.CarRentalServiceImpl;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class ManageRentalsController implements Initializable {

    @FXML private TableView<CarRentalFX> rentalsTableView;
    @FXML private TableColumn<CarRentalFX, String> customerColumn;
    @FXML private TableColumn<CarRentalFX, String> carColumn;
    @FXML private TableColumn<CarRentalFX, LocalDate> pickupDateColumn;
    @FXML private TableColumn<CarRentalFX, LocalDate> returnDateColumn;
    @FXML private TableColumn<CarRentalFX, Double> priceColumn;
    @FXML private TableColumn<CarRentalFX, String> statusColumn;
    @FXML private TableColumn<CarRentalFX, Void> actionsColumn;
    @FXML private Label statusLabel;

    private final CarRentalServiceImpl rentalService = new CarRentalServiceImpl();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setupTableColumns();
        loadTableData();
    }

    private void setupTableColumns() {
        customerColumn.setCellValueFactory(cellData -> cellData.getValue().getCustomer().customerNameProperty());
        carColumn.setCellValueFactory(cellData -> cellData.getValue().getCar().carNameProperty());
        pickupDateColumn.setCellValueFactory(new PropertyValueFactory<>("pickupDate"));
        returnDateColumn.setCellValueFactory(new PropertyValueFactory<>("returnDate"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("rentPrice"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        // Custom cell for action buttons
        actionsColumn.setCellFactory(param -> new TableCell<>() {
            private final Button confirmButton = new Button("Confirm");
            private final Button cancelButton = new Button("Cancel");
            private final HBox pane = new HBox(5, confirmButton, cancelButton);

            {
                pane.setAlignment(Pos.CENTER);
                confirmButton.setOnAction(event -> {
                    CarRentalFX rental = getTableView().getItems().get(getIndex());
                    handleConfirm(rental);
                });
                cancelButton.setOnAction(event -> {
                    CarRentalFX rental = getTableView().getItems().get(getIndex());
                    handleCancel(rental);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    CarRentalFX rental = getTableView().getItems().get(getIndex());
                    // Only show buttons if status is PENDING
                    if (rental.getStatus().equals(CarRentalStatus.PENDING.name())) {
                        setGraphic(pane);
                    } else {
                        setGraphic(null);
                    }
                }
            }
        });
    }

    private void loadTableData() {
        ObservableList<CarRentalFX> rentals = rentalService.findAllRentals();
        rentalsTableView.setItems(rentals);
        statusLabel.setText("Loaded " + rentals.size() + " rentals.");
    }

    private void handleConfirm(CarRentalFX rental) {
        rentalService.confirmRental(rental.getCustomer().getId(), rental.getCar().getId());
        statusLabel.setText("Confirmed rental for " + rental.getCustomer().getCustomerName());
        handleRefresh();
    }

    private void handleCancel(CarRentalFX rental) {
        rentalService.cancelRental(rental.getCustomer().getId(), rental.getCar().getId());
        statusLabel.setText("Cancelled rental for " + rental.getCustomer().getCustomerName());
        handleRefresh();
    }

    @FXML
    private void handleRefresh() {
        loadTableData();
    }
}