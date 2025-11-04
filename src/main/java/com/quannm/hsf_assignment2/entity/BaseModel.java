package com.quannm.hsf_assignment2.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@MappedSuperclass
public abstract class BaseModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @CreationTimestamp
    @Column(name = "createdat", updatable = false) // Chỉ định tên cột cũ
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updatedat") // Chỉ định tên cột cũ
    private LocalDateTime updatedAt;
}