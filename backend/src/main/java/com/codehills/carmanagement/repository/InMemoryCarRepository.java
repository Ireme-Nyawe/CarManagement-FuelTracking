package com.codehills.carmanagement.repository;

import com.codehills.carmanagement.model.Car;

import java.util.*;

import org.springframework.stereotype.Repository;
@Repository
public class InMemoryCarRepository implements CarRepository {

    private final Map<Long, Car> carStorage = new HashMap<>();
    private long currentId = 1;

    @Override
    public Car save(Car car) {
        if (car.getId() == 0) {
            car.setId(currentId++);
        }
        carStorage.put(car.getId(), car);
        return car;
    }

    @Override
    public Optional<Car> findById(long id) {
        return Optional.ofNullable(carStorage.get(id));
    }

    @Override
    public List<Car> findAll() {
        return new ArrayList<>(carStorage.values());
    }
}
