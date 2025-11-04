package com.quannm.hsf_assignment2.model;

import javafx.beans.property.*;
import java.time.LocalDate;

public class CustomerFX {

    private final LongProperty id;
    private final StringProperty customerName;
    private final StringProperty email;
    private final StringProperty mobile;
    private final ObjectProperty<LocalDate> birthday;
    private final StringProperty identityCard;
    private final StringProperty role; // "Admin" hoặc "Customer"

    public CustomerFX(Long id, String customerName, String email, String mobile, LocalDate birthday, String identityCard, String role) {
        this.id = new SimpleLongProperty(id);
        this.customerName = new SimpleStringProperty(customerName);
        this.email = new SimpleStringProperty(email);
        this.mobile = new SimpleStringProperty(mobile);
        this.birthday = new SimpleObjectProperty<>(birthday);
        this.identityCard = new SimpleStringProperty(identityCard);
        this.role = new SimpleStringProperty(role);
    }

    // --- Getters ---
    public long getId() { return id.get(); }
    public String getCustomerName() { return customerName.get(); }
    public String getEmail() { return email.get(); }
    public String getMobile() { return mobile.get(); }
    public LocalDate getBirthday() { return birthday.get(); }
    public String getIdentityCard() { return identityCard.get(); }
    public String getRole() { return role.get(); }

    // --- Setters ---
    public void setId(long id) { this.id.set(id); }
    public void setCustomerName(String customerName) { this.customerName.set(customerName); }
    public void setEmail(String email) { this.email.set(email); }
    public void setMobile(String mobile) { this.mobile.set(mobile); }
    public void setBirthday(LocalDate birthday) { this.birthday.set(birthday); }
    public void setIdentityCard(String identityCard) { this.identityCard.set(identityCard); }
    public void setRole(String role) { this.role.set(role); }

    // --- Property Accessors ---
    public LongProperty idProperty() { return id; }
    public StringProperty customerNameProperty() { return customerName; }
    public StringProperty emailProperty() { return email; }
    public StringProperty mobileProperty() { return mobile; }
    public ObjectProperty<LocalDate> birthdayProperty() { return birthday; }
    public StringProperty identityCardProperty() { return identityCard; }
    public StringProperty roleProperty() { return role; }
}