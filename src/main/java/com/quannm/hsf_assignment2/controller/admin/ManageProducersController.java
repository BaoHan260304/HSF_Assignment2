package com.quannm.hsf_assignment2.controller.admin;

import com.quannm.hsf_assignment2.model.CarProducerFX;
import com.quannm.hsf_assignment2.service.impl.CarProducerServiceImpl;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;
import java.util.Optional;
import java.util.ResourceBundle;

public class ManageProducersController implements Initializable {

    @FXML private TableView<CarProducerFX> producersTableView;
    @FXML private TableColumn<CarProducerFX, Long> idColumn;
    @FXML private TableColumn<CarProducerFX, String> nameColumn;
    @FXML private TableColumn<CarProducerFX, String> countryColumn;
    @FXML private TableColumn<CarProducerFX, Void> actionsColumn;
    @FXML private Label statusLabel;

    private final CarProducerServiceImpl producerService = new CarProducerServiceImpl();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setupTableColumns();
        loadTableData();
    }

    private void setupTableColumns() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("producerName"));
        countryColumn.setCellValueFactory(new PropertyValueFactory<>("country"));

        actionsColumn.setCellFactory(param -> new TableCell<>() {
            private final Button editButton = new Button("Edit");
            private final Button deleteButton = new Button("Delete");
            private final HBox pane = new HBox(5, editButton, deleteButton);

            {
                pane.setAlignment(Pos.CENTER);
                editButton.setOnAction(event -> {
                    CarProducerFX producer = getTableView().getItems().get(getIndex());
                    handleEdit(producer);
                });
                deleteButton.setOnAction(event -> {
                    CarProducerFX producer = getTableView().getItems().get(getIndex());
                    handleDelete(producer);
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
        ObservableList<CarProducerFX> producers = producerService.getAllProducers();
        producersTableView.setItems(producers);
        statusLabel.setText("Loaded " + producers.size() + " producers.");
    }

    @FXML
    private void handleAddNew(ActionEvent event) {
        showProducerForm(null);
    }

    private void handleEdit(CarProducerFX producer) {
        showProducerForm(producer);
    }

    private void handleDelete(CarProducerFX producer) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Deletion");
        alert.setHeaderText("Delete Producer: " + producer.getProducerName());
        alert.setContentText("Are you sure? This action cannot be undone. This may fail if the producer is linked to existing cars.");

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                producerService.deleteProducer(producer);
                statusLabel.setText("Successfully deleted producer: " + producer.getProducerName());
                handleRefresh();
            } catch (Exception e) {
                Alert errorAlert = new Alert(Alert.AlertType.ERROR);
                errorAlert.setTitle("Deletion Error");
                errorAlert.setHeaderText("Could not delete producer.");
                errorAlert.setContentText("Reason: " + e.getMessage());
                errorAlert.showAndWait();
            }
        }
    }

    @FXML
    private void handleRefresh() {
        loadTableData();
    }

    private void showProducerForm(CarProducerFX producer) {
        try {
            FXMLLoader loader = new FXMLLoader(Objects.requireNonNull(getClass().getResource("/com/quannm/hsf_assignment2/fxml/admin/producer-form.fxml")));
            Parent root = loader.load();

            ProducerFormController controller = loader.getController();
            controller.setProducer(producer);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle(producer == null ? "Add New Producer" : "Edit Producer");
            stage.setScene(new Scene(root));
            stage.setResizable(false);
            stage.showAndWait();

            if (controller.isSaved()) {
                producerService.saveProducer(controller.getProducer());
                statusLabel.setText("Successfully saved producer: " + controller.getProducer().getProducerName());
                handleRefresh();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}