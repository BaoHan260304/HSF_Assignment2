package com.quannm.hsf_assignment2.model;

import javafx.beans.property.*;
import java.time.LocalDate;

public class CarRentalFX {

    private final LongProperty id;
    private final ObjectProperty<CustomerFX> customer;
    private final ObjectProperty<CarFX> car;
    private final ObjectProperty<LocalDate> pickupDate;
    private final ObjectProperty<LocalDate> returnDate;
    private final DoubleProperty rentPrice; // Giá tại thời điểm thuê
    private final DoubleProperty deposit;   // Tiền cọc
    private final StringProperty status;    // Ví dụ: "Đã xác nhận", "Đang thuê", "Đã trả"

    public CarRentalFX(Long id, CustomerFX customer, CarFX car, LocalDate pickupDate, LocalDate returnDate, Double rentPrice, Double deposit, String status) {
        this.id = new SimpleLongProperty(id);
        this.customer = new SimpleObjectProperty<>(customer);
        this.car = new SimpleObjectProperty<>(car);
        this.pickupDate = new SimpleObjectProperty<>(pickupDate);
        this.returnDate = new SimpleObjectProperty<>(returnDate);
        this.rentPrice = new SimpleDoubleProperty(rentPrice);
        this.deposit = new SimpleDoubleProperty(deposit);
        this.status = new SimpleStringProperty(status);
    }

    // --- Getters ---
    public long getId() { return id.get(); }
    public CustomerFX getCustomer() { return customer.get(); }
    public CarFX getCar() { return car.get(); }
    public LocalDate getPickupDate() { return pickupDate.get(); }
    public LocalDate getReturnDate() { return returnDate.get(); }
    public double getRentPrice() { return rentPrice.get(); }
    public double getDeposit() { return deposit.get(); }
    public String getStatus() { return status.get(); }

    // --- Setters ---
    public void setId(long id) { this.id.set(id); }
    public void setCustomer(CustomerFX customer) { this.customer.set(customer); }
    public void setCar(CarFX car) { this.car.set(car); }
    public void setPickupDate(LocalDate pickupDate) { this.pickupDate.set(pickupDate); }
    public void setReturnDate(LocalDate returnDate) { this.returnDate.set(returnDate); }
    public void setRentPrice(double rentPrice) { this.rentPrice.set(rentPrice); }
    public void setDeposit(double deposit) { this.deposit.set(deposit); }
    public void setStatus(String status) { this.status.set(status); }

    // --- Property Accessors ---
    public LongProperty idProperty() { return id; }
    public ObjectProperty<CustomerFX> customerProperty() { return customer; }
    public ObjectProperty<CarFX> carProperty() { return car; }
    public ObjectProperty<LocalDate> pickupDateProperty() { return pickupDate; }
    public ObjectProperty<LocalDate> returnDateProperty() { return returnDate; }
    public DoubleProperty rentPriceProperty() { return rentPrice; }
    public DoubleProperty depositProperty() { return deposit; }
    public StringProperty statusProperty() { return status; }
}