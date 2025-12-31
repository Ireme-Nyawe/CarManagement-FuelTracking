package com.codehills.carmanagement.service;

import com.codehills.carmanagement.exception.NotFoundException;
import com.codehills.carmanagement.model.Car;
import com.codehills.carmanagement.model.FuelEntry;
import com.codehills.carmanagement.model.FuelStats;
import com.codehills.carmanagement.repository.CarRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarService {

    private final CarRepository carRepository;

    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    // Create a new car
    public Car createCar(String brand, String model, int year) {
        Car car = new Car(0, brand, model, year);
        return carRepository.save(car);
    }

    // List all cars
    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    // Add fuel entry to a car
    public FuelEntry addFuel(long carId, double liters, double price, double odometer) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new NotFoundException("Car with id " + carId + " not found"));
        FuelEntry fuelEntry = new FuelEntry(liters, price, odometer);
        car.addFuelEntry(fuelEntry);
        return fuelEntry;
    }

    // Calculate fuel statistics
    public FuelStats calculateFuelStats(long carId) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new NotFoundException("Car with id " + carId + " not found"));

        List<FuelEntry> entries = car.getFuelEntries();
        if (entries.isEmpty()) {
            return new FuelStats(0, 0, 0);
        }

        double totalFuel = entries.stream().mapToDouble(FuelEntry::getLiters).sum();
        double totalCost = entries.stream().mapToDouble(FuelEntry::getPrice).sum();

        double totalDistance = entries.size() > 1 ?
                entries.get(entries.size() - 1).getOdometer() - entries.get(0).getOdometer() : 0;

        double avgConsumption = totalDistance > 0 ? (totalFuel / totalDistance) * 100 : 0;

        return new FuelStats(totalFuel, totalCost, avgConsumption);
    }
}
