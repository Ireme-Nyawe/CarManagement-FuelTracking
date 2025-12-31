package com.codehills.carmanagement.repository;

import com.codehills.carmanagement.model.Car;
import java.util.List;
import java.util.Optional;

public interface CarRepository {
    Car save(Car car);
    Optional<Car> findById(long id);
    List<Car> findAll();
}
