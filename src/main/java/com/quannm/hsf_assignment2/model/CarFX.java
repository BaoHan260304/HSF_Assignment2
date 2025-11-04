package com.quannm.hsf_assignment2.model;

import javafx.beans.property.*;
import java.time.LocalDate;

public class CarFX {

    private final LongProperty id;
    private final StringProperty carName;
    private final IntegerProperty carModelYear;
    private final StringProperty color;
    private final IntegerProperty capacity;
    private final StringProperty description;
    private final ObjectProperty<LocalDate> importDate;
    private final DoubleProperty rentPrice;
    private final StringProperty status;
    private final ObjectProperty<CarProducerFX> producer;

    public CarFX(Long id, String carName, Integer carModelYear, String color, Integer capacity,
                 String description, LocalDate importDate, Double rentPrice, String status, CarProducerFX producer) {
        // Handle null ID for new cars
        this.id = new SimpleLongProperty(id != null ? id : 0);
        this.carName = new SimpleStringProperty(carName);
        this.carModelYear = new SimpleIntegerProperty(carModelYear);
        this.color = new SimpleStringProperty(color);
        this.capacity = new SimpleIntegerProperty(capacity);
        this.description = new SimpleStringProperty(description);
        this.importDate = new SimpleObjectProperty<>(importDate);
        this.rentPrice = new SimpleDoubleProperty(rentPrice);
        this.status = new SimpleStringProperty(status);
        this.producer = new SimpleObjectProperty<>(producer);
    }

    // --- Getters ---
    public long getId() { return id.get(); }
    public String getCarName() { return carName.get(); }
    public int getCarModelYear() { return carModelYear.get(); }
    public String getColor() { return color.get(); }
    public int getCapacity() { return capacity.get(); }
    public String getDescription() { return description.get(); }
    public LocalDate getImportDate() { return importDate.get(); }
    public double getRentPrice() { return rentPrice.get(); }
    public String getStatus() { return status.get(); }
    public CarProducerFX getProducer() { return producer.get(); }

    // --- Setters ---
    public void setCarName(String carName) { this.carName.set(carName); }
    public void setId(long id) { this.id.set(id); }
    public void setCarModelYear(int carModelYear) { this.carModelYear.set(carModelYear); }
    public void setColor(String color) { this.color.set(color); }
    public void setCapacity(int capacity) { this.capacity.set(capacity); }
    public void setDescription(String description) { this.description.set(description); }
    public void setImportDate(LocalDate importDate) { this.importDate.set(importDate); }
    public void setRentPrice(double rentPrice) { this.rentPrice.set(rentPrice); }
    public void setStatus(String status) { this.status.set(status); }
    public void setProducer(CarProducerFX producer) { this.producer.set(producer); }

    // --- Property Accessors ---
    public LongProperty idProperty() { return id; }
    public StringProperty carNameProperty() { return carName; }
    public IntegerProperty carModelYearProperty() { return carModelYear; }
    public StringProperty colorProperty() { return color; }
    public IntegerProperty capacityProperty() { return capacity; }
    public StringProperty descriptionProperty() { return description; }
    public ObjectProperty<LocalDate> importDateProperty() { return importDate; }
    public DoubleProperty rentPriceProperty() { return rentPrice; }
    public StringProperty statusProperty() { return status; }
    public ObjectProperty<CarProducerFX> producerProperty() { return producer; }
}