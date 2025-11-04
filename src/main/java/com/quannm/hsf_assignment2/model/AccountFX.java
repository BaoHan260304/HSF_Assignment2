package com.quannm.hsf_assignment2.model;

import javafx.beans.property.*;

public class AccountFX {
    private final LongProperty id;
    private final StringProperty accountName;
    private final StringProperty role;

    public AccountFX(Long id, String accountName, String role) {
        this.id = new SimpleLongProperty(id);
        this.accountName = new SimpleStringProperty(accountName);
        this.role = new SimpleStringProperty(role);
    }

    // --- Getters ---
    public long getId() { return id.get(); }
    public String getAccountName() { return accountName.get(); }
    public String getRole() { return role.get(); }

    // --- Setters ---
    public void setId(long id) { this.id.set(id); }
    public void setAccountName(String accountName) { this.accountName.set(accountName); }
    public void setRole(String role) { this.role.set(role); }

    // --- Property Accessors ---
    public LongProperty idProperty() { return id; }
    public StringProperty accountNameProperty() { return accountName; }
    public StringProperty roleProperty() { return role; }
}