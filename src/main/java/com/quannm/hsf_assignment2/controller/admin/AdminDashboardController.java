package com.quannm.hsf_assignment2.controller.admin;

import com.quannm.hsf_assignment2.entity.Customer;
import com.quannm.hsf_assignment2.utils.SceneManager;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;

import java.io.IOException;
import java.util.Objects;

public class AdminDashboardController {

    @FXML
    private BorderPane mainPane; // Thêm fx:id="mainPane" cho BorderPane gốc trong dashboard.fxml

    @FXML
    private Label welcomeLabel;

    private SceneManager sceneManager = new SceneManager();

    public void initData(Customer admin) {
        welcomeLabel.setText("Welcome, " + admin.getCustomerName() + "!");
    }

    @FXML
    void handleManageCustomers() throws IOException {
        try {
            Pane view = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/quannm/hsf_assignment2/fxml/admin/manage-customers.fxml")));
            mainPane.setCenter(view);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleManageCars() {
        try {
            Pane view = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/quannm/hsf_assignment2/fxml/admin/manage-cars.fxml")));
            mainPane.setCenter(view);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleManageRentals() {
        try {
            Pane view = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/quannm/hsf_assignment2/fxml/admin/manage-rentals.fxml")));
            mainPane.setCenter(view);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleManageProducers() {
        try {
            Pane view = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/quannm/hsf_assignment2/fxml/admin/manage-producers.fxml")));
            mainPane.setCenter(view);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleViewReports() {
        try {
            Pane view = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/quannm/hsf_assignment2/fxml/admin/view-reports.fxml")));
            mainPane.setCenter(view);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleLogout(ActionEvent event) throws IOException {
        sceneManager.switchToLogin(event, "You have been logged out.");
    }
}