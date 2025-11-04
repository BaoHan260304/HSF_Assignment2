package com.quannm.hsf_assignment2.service;

import com.quannm.hsf_assignment2.entity.Car;

import java.util.List;
import java.util.Optional;

public interface CarService {
    List<Car> findAllCars();

    List<Car> findAvailableCars();

    Optional<Car> findCarById(Long id);

    Car saveCar(Car car);

    void deleteCar(Long id);
}