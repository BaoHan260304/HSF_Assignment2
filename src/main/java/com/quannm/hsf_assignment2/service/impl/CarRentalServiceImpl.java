package com.quannm.hsf_assignment2.service.impl;

import com.quannm.hsf_assignment2.entity.Car;
import com.quannm.hsf_assignment2.entity.CarRental;
import com.quannm.hsf_assignment2.entity.Customer;
import com.quannm.hsf_assignment2.enums.CarRentalStatus;
import com.quannm.hsf_assignment2.model.CarFX;
import com.quannm.hsf_assignment2.model.CarProducerFX;
import com.quannm.hsf_assignment2.model.CarRentalFX;
import com.quannm.hsf_assignment2.model.CustomerFX;
import com.quannm.hsf_assignment2.repository.CarDAO;
import com.quannm.hsf_assignment2.repository.CarRentalDAO;
import com.quannm.hsf_assignment2.repository.CustomerDAO;
import com.quannm.hsf_assignment2.service.CarRentalService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class CarRentalServiceImpl implements CarRentalService {

    private final CarRentalDAO carRentalDAO = new CarRentalDAO();
    private final CustomerDAO customerDAO = new CustomerDAO();
    private final CarDAO carDAO = new CarDAO();

    @Override
    public CarRental createRental(Long customerId, Long carId, LocalDate pickupDate, LocalDate returnDate) {
        Customer customer = customerDAO.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        // We need a findById in CarDAO
        Car car = carDAO.findById(carId).orElseThrow(() -> new RuntimeException("Car not found"));

        if (pickupDate.isAfter(returnDate)) {
            throw new IllegalArgumentException("Pickup date must be before return date");
        }

        CarRental rental = new CarRental();
        rental.setCustomer(customer);
        rental.setCar(car);
        rental.setPickupDate(pickupDate);
        rental.setReturnDate(returnDate);
        rental.setRentPrice(car.getRentPrice() * (returnDate.toEpochDay() - pickupDate.toEpochDay()));
        rental.setStatus(CarRentalStatus.PENDING); // Trạng thái chờ xác nhận

        carRentalDAO.save(rental);
        return rental;
    }

    @Override
    public ObservableList<CarRentalFX> findAllRentals() {
        List<CarRental> rentalsFromDB = carRentalDAO.findAll();
        return rentalsFromDB.stream()
                .map(this::convertToCarRentalFX)
                .collect(Collectors.toCollection(FXCollections::observableArrayList));
    }

    @Override
    public void confirmRental(Long customerId, Long carId) {
        CarRental.CarRentalId rentalId = new CarRental.CarRentalId(customerId, carId);
        CarRental rental = carRentalDAO.findById(rentalId)
                .orElseThrow(() -> new RuntimeException("Rental not found"));

        if (rental.getStatus() == CarRentalStatus.PENDING) {
            rental.setStatus(CarRentalStatus.CONFIRMED);
            rental.getCar().setStatus("Rented"); // Cập nhật trạng thái xe
            carRentalDAO.save(rental);
        }
    }

    @Override
    public void cancelRental(Long customerId, Long carId) {
        CarRental.CarRentalId rentalId = new CarRental.CarRentalId(customerId, carId);
        CarRental rental = carRentalDAO.findById(rentalId)
                .orElseThrow(() -> new RuntimeException("Rental not found"));

        rental.setStatus(CarRentalStatus.CANCELLED);
        carRentalDAO.save(rental);
    }

    @Override
    public ObservableList<CarRentalFX> getRentalHistoryForCustomer(Long customerId) {
        List<CarRental> rentalsFromDB = carRentalDAO.findByCustomerId(customerId);
        return rentalsFromDB.stream()
                .map(this::convertToCarRentalFX)
                .collect(Collectors.toCollection(FXCollections::observableArrayList));
    }

    @Override
    public ObservableList<CarRentalFX> getRentalReport(LocalDate startDate, LocalDate endDate) {
        List<CarRental> rentalsFromDB = carRentalDAO.findByDateRange(startDate, endDate);
        return rentalsFromDB.stream()
                .map(this::convertToCarRentalFX)
                .collect(Collectors.toCollection(FXCollections::observableArrayList));
    }

    private CarRentalFX convertToCarRentalFX(CarRental rental) {
        Customer customer = rental.getCustomer();
        CustomerFX customerFX = new CustomerFX(customer.getId(), customer.getCustomerName(), customer.getEmail(), customer.getMobile(), customer.getBirthday(), customer.getIdentityCard(), customer.getAccount().getRole());

        Car car = rental.getCar();
        CarProducerFX producerFX = new CarProducerFX(car.getProducer().getId(), car.getProducer().getProducerName(), car.getProducer().getAddress(), car.getProducer().getCountry());
        CarFX carFX = new CarFX(car.getId(), car.getCarName(), car.getCarModelYear(), car.getColor(), car.getCapacity(), car.getDescription(), car.getImportDate(), car.getRentPrice(), car.getStatus(), producerFX);

        // Assuming CarRental entity has a simple Long id for the FX model
        // If not, we can generate a temporary one or use a composite representation.
        // For simplicity, let's use a hash or a temporary ID. Here we use 0L as a placeholder.
        // A better approach would be to add an ID to CarRental entity if possible.
        long rentalId = rental.getCustomer().getId() * 1000 + rental.getCar().getId(); // Example of a generated ID

        return new CarRentalFX(
                rentalId,
                customerFX,
                carFX,
                rental.getPickupDate(),
                rental.getReturnDate(),
                rental.getRentPrice(),
                0.0, // Deposit, assuming 0 for now
                rental.getStatus().name()
        );
    }
}