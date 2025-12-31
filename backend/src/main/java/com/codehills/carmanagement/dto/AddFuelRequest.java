package com.codehills.carmanagement.dto;

public class AddFuelRequest {
    private double liters;
    private double price;
    private double odometer;

    public AddFuelRequest() {}

    public AddFuelRequest(double liters, double price, double odometer) {
        this.liters = liters;
        this.price = price;
        this.odometer = odometer;
    }

    // Getters and setters
    public double getLiters() { return liters; }
    public void setLiters(double liters) { this.liters = liters; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public double getOdometer() { return odometer; }
    public void setOdometer(double odometer) { this.odometer = odometer; }
}
