package com.quannm.hsf_assignment2.service;

import com.quannm.hsf_assignment2.model.CarProducerFX;
import javafx.collections.ObservableList;

public interface CarProducerService {
    ObservableList<CarProducerFX> getAllProducers();

    void saveProducer(CarProducerFX producerFX);

    void deleteProducer(CarProducerFX producerFX);
}
