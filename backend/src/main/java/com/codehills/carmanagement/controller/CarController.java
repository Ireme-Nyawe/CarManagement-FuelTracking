package com.codehills.carmanagement.controller;

import com.codehills.carmanagement.dto.AddFuelRequest;
import com.codehills.carmanagement.dto.CreateCarRequest;
import com.codehills.carmanagement.dto.FuelStatsResponse;
import com.codehills.carmanagement.exception.BadRequestException;
import com.codehills.carmanagement.model.Car;
import com.codehills.carmanagement.model.FuelStats;
import com.codehills.carmanagement.model.FuelEntry;
import com.codehills.carmanagement.service.CarService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    // Create a car
    @PostMapping
    public ResponseEntity<Car> createCar(@RequestBody CreateCarRequest request) {
        // Optional basic validation
        if (request.getBrand() == null || request.getBrand().isBlank() ||
            request.getModel() == null || request.getModel().isBlank() ||
            request.getYear() <= 1900) {
            throw new BadRequestException("Invalid car data");
        }

        // Check duplicate car
        boolean exists = carService.getAllCars().stream()
                .anyMatch(c -> c.getBrand().equalsIgnoreCase(request.getBrand())
                        && c.getModel().equalsIgnoreCase(request.getModel())
                        && c.getYear() == request.getYear());

        if (exists) {
            throw new BadRequestException("Car already exists");
        }

        Car car = carService.createCar(request.getBrand(), request.getModel(), request.getYear());
        return new ResponseEntity<>(car, HttpStatus.CREATED);
    }

    // List all cars
    @GetMapping
    public ResponseEntity<List<Car>> listCars() {
        List<Car> cars = carService.getAllCars();
        return ResponseEntity.ok(cars);
    }

    // Add fuel entry
    @PostMapping("/{id}/fuel")
    public ResponseEntity<FuelEntry> addFuel(@PathVariable long id, @RequestBody AddFuelRequest request) {
        if (request.getLiters() <= 0 || request.getPrice() <= 0 || request.getOdometer() < 0) {
            throw new BadRequestException("Fuel entry values must be positive");
        }

        FuelEntry fuelEntry = carService.addFuel(id, request.getLiters(), request.getPrice(), request.getOdometer());
        return new ResponseEntity<>(fuelEntry, HttpStatus.CREATED);
    }

    // Get fuel stats
    @GetMapping("/{id}/fuel/stats")
    public ResponseEntity<FuelStatsResponse> getFuelStats(@PathVariable long id) {
        FuelStats stats = carService.calculateFuelStats(id);
        FuelStatsResponse response = new FuelStatsResponse(
                stats.getTotalFuel(),
                stats.getTotalCost(),
                stats.getAvgConsumptionPer100km()
        );
        return ResponseEntity.ok(response);
    }
}
