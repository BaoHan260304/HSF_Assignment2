package com.quannm.hsf_assignment2.controller.admin;

import com.quannm.hsf_assignment2.model.CustomerFX;
import com.quannm.hsf_assignment2.service.impl.CustomerServiceImpl;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;
import java.util.Optional;
import java.util.ResourceBundle;

public class ManageCustomersController implements Initializable {

    @FXML private TableView<CustomerFX> customersTableView;
    @FXML private TableColumn<CustomerFX, Long> idColumn;
    @FXML private TableColumn<CustomerFX, String> nameColumn;
    @FXML private TableColumn<CustomerFX, String> emailColumn;
    @FXML private TableColumn<CustomerFX, String> mobileColumn;
    @FXML private TableColumn<CustomerFX, String> roleColumn;
    @FXML private TableColumn<CustomerFX, Void> actionsColumn;
    @FXML private Label statusLabel;

    private final CustomerServiceImpl customerService = new CustomerServiceImpl();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setupTableColumns();
        loadTableData();
    }

    private void setupTableColumns() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        mobileColumn.setCellValueFactory(new PropertyValueFactory<>("mobile"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));

        actionsColumn.setCellFactory(param -> new TableCell<>() {
            private final Button editButton = new Button("Edit");
            private final Button inactiveButton = new Button("Inactive");
            private final HBox pane = new HBox(5, editButton, inactiveButton);

            {
                pane.setAlignment(Pos.CENTER);
                editButton.setOnAction(event -> {
                    CustomerFX customer = getTableView().getItems().get(getIndex());
                    handleEditCustomer(customer);
                });
                inactiveButton.setOnAction(event -> {
                    CustomerFX customer = getTableView().getItems().get(getIndex());
                    handleInactiveCustomer(customer);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
    }

    private void loadTableData() {
        ObservableList<CustomerFX> customers = customerService.getAllActiveCustomers();
        customersTableView.setItems(customers);
        statusLabel.setText("Loaded " + customers.size() + " active customers.");
    }

    private void handleEditCustomer(CustomerFX customer) {
        try {
            FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(getClass().getResource("/com/quannm/hsf_assignment2/fxml/admin/customer-form.fxml")));
            Parent root = loader.load();

            CustomerFormController controller = loader.getController();
            controller.setCustomer(customer);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Edit Customer");
            stage.setScene(new Scene(root));
            stage.setResizable(false);
            stage.showAndWait();

            if (controller.isSaved()) {
                customerService.updateCustomerDetails(controller.getCustomer());
                statusLabel.setText("Successfully updated customer: " + controller.getCustomer().getCustomerName());
                handleRefresh();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleInactiveCustomer(CustomerFX customer) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Inactivation");
        alert.setHeaderText("Inactivate Customer: " + customer.getCustomerName());
        alert.setContentText("Are you sure you want to make this customer inactive? They will not be able to log in.");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            customerService.inActiveCustomer(customer.getId());
            statusLabel.setText("Inactivated customer: " + customer.getCustomerName());
            handleRefresh();
        }
    }

    @FXML
    private void handleRefresh() {
        loadTableData();
    }
}