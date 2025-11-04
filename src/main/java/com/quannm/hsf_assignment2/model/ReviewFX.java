package com.quannm.hsf_assignment2.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class ReviewFX {

    private final ObjectProperty<CustomerFX> customer;
    private final ObjectProperty<CarFX> car;
    private final IntegerProperty reviewStar;
    private final StringProperty comment;

    public ReviewFX(CustomerFX customer, CarFX car, Integer reviewStar, String comment) {
        this.customer = new SimpleObjectProperty<>(customer);
        this.car = new SimpleObjectProperty<>(car);
        this.reviewStar = new SimpleIntegerProperty(reviewStar);
        this.comment = new SimpleStringProperty(comment);
    }

    // --- Getters ---
    public CustomerFX getCustomer() { return customer.get(); }
    public CarFX getCar() { return car.get(); }
    public int getReviewStar() { return reviewStar.get(); }
    public String getComment() { return comment.get(); }

    // --- Setters ---
    public void setCustomer(CustomerFX customer) { this.customer.set(customer); }
    public void setCar(CarFX car) { this.car.set(car); }
    public void setReviewStar(int reviewStar) { this.reviewStar.set(reviewStar); }
    public void setComment(String comment) { this.comment.set(comment); }

    // --- Property Accessors ---
    public ObjectProperty<CustomerFX> customerProperty() { return customer; }
    public ObjectProperty<CarFX> carProperty() { return car; }
    public IntegerProperty reviewStarProperty() { return reviewStar; }
    public StringProperty commentProperty() { return comment; }
}
