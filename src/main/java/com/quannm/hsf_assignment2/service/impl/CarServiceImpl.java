package com.quannm.hsf_assignment2.service.impl;

import com.quannm.hsf_assignment2.entity.Car;
import com.quannm.hsf_assignment2.entity.CarProducer;
import com.quannm.hsf_assignment2.model.CarFX;
import com.quannm.hsf_assignment2.model.CarProducerFX;
import com.quannm.hsf_assignment2.repository.CarDAO;
import com.quannm.hsf_assignment2.repository.CarProducerDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;
import java.util.stream.Collectors;

public class CarServiceImpl {

    private final CarDAO carDAO = new CarDAO();
    private final CarProducerDAO carProducerDAO = new CarProducerDAO();

    public ObservableList<CarFX> getAllCars() {
        List<Car> carsFromDB = carDAO.findAll();
        return carsFromDB.stream()
                .map(this::convertToCarFX)
                .collect(Collectors.toCollection(FXCollections::observableArrayList));
    }

    public ObservableList<CarFX> findAvailableCars() {
        List<Car> carsFromDB = carDAO.findAvailable();
        return carsFromDB.stream()
                .map(this::convertToCarFX)
                .collect(Collectors.toCollection(FXCollections::observableArrayList));
    }

    public ObservableList<CarProducerFX> getAllProducers() {
        List<CarProducer> producersFromDB = carProducerDAO.findAll();
        return producersFromDB.stream()
                .map(p -> new CarProducerFX(p.getId(), p.getProducerName(), p.getAddress(), p.getCountry()))
                .collect(Collectors.toCollection(FXCollections::observableArrayList));
    }

    public void saveCar(CarFX carFX) {
        Car car = convertToCarEntity(carFX);
        carDAO.save(car);
    }

    public void deleteCar(CarFX carFX) {
        carDAO.deleteById(carFX.getId());
    }

    public void softDeleteCar(CarFX carFX) {
        Car car = carDAO.findById(carFX.getId())
                .orElseThrow(() -> new RuntimeException("Car not found with id: " + carFX.getId()));
        car.setStatus("INACTIVE"); // Or any status you define for deleted cars
        carDAO.save(car);
    }

    private CarFX convertToCarFX(Car car) {
        CarProducer producer = car.getProducer();
        CarProducerFX producerFX = (producer != null)
                ? new CarProducerFX(producer.getId(), producer.getProducerName(), producer.getAddress(), producer.getCountry())
                : null;

        return new CarFX(
                car.getId(), car.getCarName(), car.getCarModelYear(),
                car.getColor(), car.getCapacity(), car.getDescription(),
                car.getImportDate(), car.getRentPrice(), car.getStatus(),
                producerFX
        );
    }

    private Car convertToCarEntity(CarFX carFX) {
        Car car = new Car();
        car.setId(carFX.getId());
        car.setCarName(carFX.getCarName());
        car.setCarModelYear(carFX.getCarModelYear());
        car.setColor(carFX.getColor());
        car.setCapacity(carFX.getCapacity());
        car.setDescription(carFX.getDescription());
        car.setImportDate(carFX.getImportDate());
        car.setRentPrice(carFX.getRentPrice());
        car.setStatus(carFX.getStatus());

        // Convert ProducerFX back to Producer entity
        CarProducerFX producerFX = carFX.getProducer();
        if (producerFX != null) {
            // Lấy đối tượng Producer thực sự từ DB thay vì tạo mới
            CarProducer producer = carProducerDAO.findById(producerFX.getId())
                    .orElseThrow(() -> new RuntimeException("Producer not found with id: " + producerFX.getId()));
            car.setProducer(producer);
        }
        return car;
    }
}