package com.codehills.carmanagement.model;

import java.util.ArrayList;
import java.util.List;

public class Car {
	private long id;            // unique car identifier
	private String brand;
	private String model;
	private int year;
	private List<FuelEntry> fuelEntries = new ArrayList<>(); // all fuel records

	public Car(long id, String brand, String model, int year) {
		this.id = id;
		this.brand = brand;
		this.model = model;
		this.year = year;
	}

	// Getters and setters
	public long getId() { return id; }
	public void setId(long id) { this.id = id; }

	public String getBrand() { return brand; }
	public void setBrand(String brand) { this.brand = brand; }

	public String getModel() { return model; }
	public void setModel(String model) { this.model = model; }

	public int getYear() { return year; }
	public void setYear(int year) { this.year = year; }

	public List<FuelEntry> getFuelEntries() { return fuelEntries; }

	public void addFuelEntry(FuelEntry entry) {
		this.fuelEntries.add(entry);
	}
}
