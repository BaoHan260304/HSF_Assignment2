package com.quannm.hsf_assignment2.utils;

import com.quannm.hsf_assignment2.HelloApplication;
import com.quannm.hsf_assignment2.controller.LoginController;
import com.quannm.hsf_assignment2.controller.customer.CustomerDashboardController;
import com.quannm.hsf_assignment2.controller.admin.AdminDashboardController;
import com.quannm.hsf_assignment2.entity.Customer;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class SceneManager {

    private Stage getStageFromEvent(ActionEvent event) {
        return (Stage) ((Node) event.getSource()).getScene().getWindow();
    }

    private void switchScene(ActionEvent event, String fxmlFile, String title) throws IOException {
        FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(HelloApplication.class.getResource("fxml/" + fxmlFile)));
        Parent root = loader.load();
        Stage stage = getStageFromEvent(event);
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle(title);
        stage.show();
    }

    public void switchToLogin(ActionEvent event, String message) throws IOException {
        FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(HelloApplication.class.getResource("fxml/login.fxml")));
        Parent root = loader.load();

        // Truyền thông báo thành công (nếu có) sang LoginController
        if (message != null && !message.isEmpty()) {
            LoginController loginController = loader.getController();
            loginController.setSuccessMessage(message);
        }

        Stage stage = getStageFromEvent(event);
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("FU Car Renting System - Login");
        stage.show();
    }

    public void switchToRegister(ActionEvent event) throws IOException {
        switchScene(event, "register.fxml", "FU Car Renting System - Register");
    }

    public void switchToAdminDashboard(ActionEvent event, Customer customer) throws IOException {
        FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(HelloApplication.class.getResource("fxml/admin/dashboard.fxml")));
        Parent root = loader.load();

        // Lấy controller và truyền dữ liệu người dùng admin vào
        AdminDashboardController controller = loader.getController();
        controller.initData(customer);

        Stage stage = getStageFromEvent(event);
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Admin Dashboard - FU Car Renting System");
        stage.setResizable(true); // Cho phép thay đổi kích thước cửa sổ dashboard
        stage.show();
    }

    public void switchToCustomerDashboard(ActionEvent event, Customer customer) throws IOException {
        FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(HelloApplication.class.getResource("fxml/customer/dashboard.fxml")));
        Parent root = loader.load();

        // Lấy controller và truyền dữ liệu người dùng vào
        CustomerDashboardController controller = loader.getController();
        controller.initData(customer);

        Stage stage = getStageFromEvent(event);
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Customer Dashboard - FU Car Renting System");
        stage.setResizable(true);
        stage.show();
    }
}