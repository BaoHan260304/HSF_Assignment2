package com.quannm.hsf_assignment2.service;

import com.quannm.hsf_assignment2.entity.CarRental;
import com.quannm.hsf_assignment2.model.CarRentalFX;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.util.List;

public interface CarRentalService {
    CarRental createRental(Long customerId, Long carId, LocalDate pickupDate, LocalDate returnDate);

    // Thay đổi kiểu trả về để phù hợp với JavaFX
    ObservableList<CarRentalFX> findAllRentals();

    void confirmRental(Long customerId, Long carId);

    void cancelRental(Long customerId, Long carId);

    ObservableList<CarRentalFX> getRentalHistoryForCustomer(Long customerId);

    ObservableList<CarRentalFX> getRentalReport(LocalDate startDate, LocalDate endDate);
}