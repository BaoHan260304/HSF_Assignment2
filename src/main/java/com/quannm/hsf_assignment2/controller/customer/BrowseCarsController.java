package com.quannm.hsf_assignment2.controller.customer;

import com.quannm.hsf_assignment2.HelloApplication;
import com.quannm.hsf_assignment2.entity.Customer;
import com.quannm.hsf_assignment2.model.CarFX;
import com.quannm.hsf_assignment2.service.impl.CarServiceImpl;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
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
import java.util.ResourceBundle;

public class BrowseCarsController implements Initializable {

    @FXML
    private TableView<CarFX> carsTableView;
    @FXML
    private TableColumn<CarFX, String> nameColumn;
    @FXML
    private TableColumn<CarFX, Integer> modelYearColumn;
    @FXML
    private TableColumn<CarFX, String> colorColumn;
    @FXML
    private TableColumn<CarFX, Integer> capacityColumn;
    @FXML
    private TableColumn<CarFX, Double> priceColumn;
    @FXML
    private TableColumn<CarFX, Void> actionsColumn;
    @FXML
    private Label statusLabel;

    private final CarServiceImpl carService = new CarServiceImpl();
    private Customer currentUser;

    public void initData(Customer customer) {
        this.currentUser = customer;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setupTableColumns();
        loadTableData();
    }

    private void setupTableColumns() {
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("carName"));
        modelYearColumn.setCellValueFactory(new PropertyValueFactory<>("carModelYear"));
        colorColumn.setCellValueFactory(new PropertyValueFactory<>("color"));
        capacityColumn.setCellValueFactory(new PropertyValueFactory<>("capacity"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("rentPrice"));

        // Custom cell for action buttons
        actionsColumn.setCellFactory(param -> new TableCell<>() {
            private final Button bookButton = new Button("Book Now");
            private final HBox pane = new HBox(bookButton);

            {
                pane.setAlignment(Pos.CENTER);
                bookButton.setOnAction(event -> {
                    CarFX car = getTableView().getItems().get(getIndex());
                    handleBookNow(car);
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
        ObservableList<CarFX> cars = carService.findAvailableCars();
        carsTableView.setItems(cars);
        statusLabel.setText("Found " + cars.size() + " available cars.");
    }

    private void handleBookNow(CarFX car) {
        try {
            FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(HelloApplication.class.getResource("fxml/customer/booking-form.fxml")));
            Parent root = loader.load();

            // Lấy controller của form đặt xe và truyền dữ liệu vào
            BookingFormController controller = loader.getController();
            controller.initData(car, currentUser);

            // Tạo một cửa sổ dialog mới
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL); // Chặn tương tác với cửa sổ chính
            stage.setTitle("Book Car");
            stage.setScene(new Scene(root));
            stage.setResizable(false);
            stage.showAndWait(); // Hiển thị và chờ cho đến khi nó được đóng

            // Sau khi dialog đóng, kiểm tra xem việc đặt xe có thành công không
            if (controller.isBookingSuccessful()) {
                statusLabel.setText("Booking request for '" + car.getCarName() + "' sent successfully!");
                loadTableData(); // Tải lại danh sách xe (xe vừa đặt sẽ biến mất)
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}