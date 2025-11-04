package com.quannm.hsf_assignment2.service.impl;

import com.quannm.hsf_assignment2.entity.CarProducer;
import com.quannm.hsf_assignment2.model.CarProducerFX;
import com.quannm.hsf_assignment2.repository.CarProducerDAO;
import com.quannm.hsf_assignment2.service.CarProducerService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;
import java.util.stream.Collectors;

public class CarProducerServiceImpl implements CarProducerService {

    private final CarProducerDAO producerDAO = new CarProducerDAO();

    @Override
    public ObservableList<CarProducerFX> getAllProducers() {
        List<CarProducer> producersFromDB = producerDAO.findAll();
        return producersFromDB.stream()
                .map(p -> new CarProducerFX(p.getId(), p.getProducerName(), p.getAddress(), p.getCountry()))
                .collect(Collectors.toCollection(FXCollections::observableArrayList));
    }

    @Override
    public void saveProducer(CarProducerFX producerFX) {
        CarProducer producer = convertToEntity(producerFX);
        producerDAO.save(producer);
    }

    @Override
    public void deleteProducer(CarProducerFX producerFX) {
        producerDAO.deleteById(producerFX.getId());
    }

    private CarProducer convertToEntity(CarProducerFX producerFX) {
        CarProducer producer = new CarProducer();
        producer.setId(producerFX.getId());
        producer.setProducerName(producerFX.getProducerName());
        producer.setAddress(producerFX.getAddress());
        producer.setCountry(producerFX.getCountry());
        return producer;
    }
}