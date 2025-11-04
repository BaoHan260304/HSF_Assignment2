package com.quannm.hsf_assignment2.controller.admin;

import com.quannm.hsf_assignment2.model.CarFX;
import com.quannm.hsf_assignment2.service.impl.CarServiceImpl;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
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

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.util.Objects;
import java.util.Optional;
import java.util.ResourceBundle;

public class ManageCarsController implements Initializable {

    @FXML
    private TableView<CarFX> carsTableView;
    @FXML
    private TableColumn<CarFX, Long> idColumn;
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
    private TableColumn<CarFX, String> statusColumn;
    @FXML
    private TableColumn<CarFX, String> producerColumn;
    @FXML
    private TableColumn<CarFX, Void> actionsColumn;
    @FXML
    private Label statusLabel;

    private final CarServiceImpl carService = new CarServiceImpl();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setupTableColumns();
        loadTableData();
    }

    private void setupTableColumns() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("carName"));
        modelYearColumn.setCellValueFactory(new PropertyValueFactory<>("carModelYear"));
        colorColumn.setCellValueFactory(new PropertyValueFactory<>("color"));
        capacityColumn.setCellValueFactory(new PropertyValueFactory<>("capacity"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("rentPrice"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        producerColumn.setCellValueFactory(cellData -> cellData.getValue().getProducer().producerNameProperty());

        // Custom cell for action buttons
        actionsColumn.setCellFactory(param -> new TableCell<>() {
            private final Button editButton = new Button("Edit");
            private final Button deleteButton = new Button("Delete");
            private final HBox pane = new HBox(5, editButton, deleteButton);

            {
                pane.setAlignment(Pos.CENTER);
                editButton.setOnAction(event -> {
                    CarFX car = getTableView().getItems().get(getIndex());
                    handleEditCar(car);
                });
                deleteButton.setOnAction(event -> {
                    CarFX car = getTableView().getItems().get(getIndex());
                    handleDeleteCar(car);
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
        ObservableList<CarFX> cars = carService.getAllCars();
        carsTableView.setItems(cars);
        statusLabel.setText("Loaded " + cars.size() + " cars.");
    }

    @FXML
    private void handleAddNewCar(ActionEvent event) {
        showCarForm(null);
    }

    private void handleEditCar(CarFX car) {
        showCarForm(car);
    }

    private void handleDeleteCar(CarFX car) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Deletion");
        alert.setHeaderText("Delete Car: " + car.getCarName());
        alert.setContentText("Are you sure? This will set the car's status to 'INACTIVE' and it will not be available for booking. This action can be undone later.");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                carService.softDeleteCar(car);
                statusLabel.setText("Successfully set car '" + car.getCarName() + "' to inactive.");
                handleRefresh();
            } catch (Exception e) {
                Alert errorAlert = new Alert(Alert.AlertType.ERROR);
                errorAlert.setTitle("Error");
                errorAlert.setHeaderText("Could not update car status.");
                errorAlert.setContentText("Reason: " + e.getMessage());
                errorAlert.showAndWait();
            }
        }
    }

    @FXML
    private void handleRefresh() { loadTableData(); }

    private void showCarForm(CarFX car) {
        try {
            FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(getClass().getResource("/com/quannm/hsf_assignment2/fxml/admin/car-form.fxml")));
            Parent root = loader.load();

            CarFormController controller = loader.getController();
            controller.setCar(car, carService.getAllProducers());

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle(car == null ? "Add New Car" : "Edit Car");
            stage.setScene(new Scene(root));
            stage.showAndWait(); // Show window and wait for it to be closed

            if (controller.isSaved()) {
                carService.saveCar(controller.getCar());
                statusLabel.setText("Successfully saved car: " + controller.getCar().getCarName());
                handleRefresh();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}