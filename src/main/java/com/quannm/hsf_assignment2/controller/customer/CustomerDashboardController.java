package com.quannm.hsf_assignment2.controller.customer;

import com.quannm.hsf_assignment2.HelloApplication;
import com.quannm.hsf_assignment2.entity.Customer;
import com.quannm.hsf_assignment2.utils.SceneManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;

import java.io.IOException;
import java.util.Objects;

public class CustomerDashboardController {

    @FXML
    private BorderPane mainPane;

    @FXML
    private Label welcomeLabel;

    private Customer currentUser;
    private final SceneManager sceneManager = new SceneManager();

    public void initData(Customer customer) {
        this.currentUser = customer;
        welcomeLabel.setText("Welcome, " + currentUser.getCustomerName() + "!");
    }

    @FXML
    void handleBrowseCars() {
        try {
            // Load FXML và lấy controller
            FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(HelloApplication.class.getResource("fxml/customer/browse-cars.fxml")));
            Pane view = loader.load();

            // Truyền thông tin người dùng hiện tại sang cho BrowseCarsController
            BrowseCarsController controller = loader.getController();
            controller.initData(currentUser);

            mainPane.setCenter(view); // Đặt view vào trung tâm của dashboard
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleRentalHistory() {
        try {
            FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(HelloApplication.class.getResource("fxml/customer/rental-history.fxml")));
            Pane view = loader.load();

            RentalHistoryController controller = loader.getController();
            controller.initData(currentUser);

            mainPane.setCenter(view);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleLogout(ActionEvent event) {
        try {
            sceneManager.switchToLogin(event, "You have been logged out.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}