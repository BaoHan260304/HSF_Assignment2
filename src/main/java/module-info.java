module com.quannm.hsf_assignment2 {
    requires javafx.controls;
    requires javafx.fxml;

    // Dependencies cho Hibernate
    requires org.hibernate.orm.core;
    requires jakarta.persistence;
    requires java.naming; // Required by Hibernate

    // Dependency cho Lombok
    requires static lombok;

    // Dependency cho BCrypt
    requires spring.security.crypto;

    // Dependency cho commons-logging (cần cho spring-security-crypto)
    requires org.apache.commons.logging;

    opens com.quannm.hsf_assignment2 to javafx.fxml;
    exports com.quannm.hsf_assignment2;

    // Mở các package để JavaFX và Hibernate có thể truy cập
    // Mở package controller chính
    opens com.quannm.hsf_assignment2.controller to javafx.fxml;
    // Mở các package controller con (RẤT QUAN TRỌNG)
    opens com.quannm.hsf_assignment2.controller.admin to javafx.fxml;
    opens com.quannm.hsf_assignment2.controller.customer to javafx.fxml;
    exports com.quannm.hsf_assignment2.controller;


    // Mở package entity cho Hibernate để nó có thể đọc metadata
    opens com.quannm.hsf_assignment2.entity to org.hibernate.orm.core;
    exports com.quannm.hsf_assignment2.entity;

    // Mở package model cho JavaFX để TableView có thể hoạt động
    opens com.quannm.hsf_assignment2.model to javafx.base;
    exports com.quannm.hsf_assignment2.model;


    // Exports các package khác để có thể sử dụng trong toàn bộ ứng dụng
    exports com.quannm.hsf_assignment2.service;
    exports com.quannm.hsf_assignment2.repository;
    exports com.quannm.hsf_assignment2.utils;
}
