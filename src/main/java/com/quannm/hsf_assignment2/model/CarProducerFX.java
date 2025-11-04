package com.quannm.hsf_assignment2.model;

import javafx.beans.property.LongProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class CarProducerFX {

    private final LongProperty id;
    private final StringProperty producerName;
    private final StringProperty address;
    private final StringProperty country;

    public CarProducerFX(Long id, String producerName, String address, String country) {
        // Handle null ID for new producers
        this.id = new SimpleLongProperty(id != null ? id : 0);
        this.producerName = new SimpleStringProperty(producerName);
        this.address = new SimpleStringProperty(address);
        this.country = new SimpleStringProperty(country);
    }

    // --- Getters ---
    public long getId() { return id.get(); }
    public String getProducerName() { return producerName.get(); }
    public String getAddress() { return address.get(); }
    public String getCountry() { return country.get(); }

    // --- Setters ---
    public void setId(long id) { this.id.set(id); }
    public void setProducerName(String producerName) { this.producerName.set(producerName); }
    public void setAddress(String address) { this.address.set(address); }
    public void setCountry(String country) { this.country.set(country); }

    // --- Property Accessors (Quan trọng cho việc binding) ---
    public LongProperty idProperty() { return id; }
    public StringProperty producerNameProperty() { return producerName; }
    public StringProperty addressProperty() { return address; }
    public StringProperty countryProperty() { return country; }

    // Ghi đè toString() để hiển thị tên trong ComboBox
    @Override
    public String toString() {
        return getProducerName();
    }
}