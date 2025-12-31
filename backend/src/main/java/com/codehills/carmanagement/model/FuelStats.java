package com.codehills.carmanagement.model;

public class FuelStats {
	private double totalFuel;
	private double totalCost;
	private double avgConsumptionPer100km;

	public FuelStats(double totalFuel, double totalCost, double avgConsumptionPer100km) {
		this.totalFuel = totalFuel;
		this.totalCost = totalCost;
		this.avgConsumptionPer100km = avgConsumptionPer100km;
	}

	// Getters
	public double getTotalFuel() { return totalFuel; }
	public double getTotalCost() { return totalCost; }
	public double getAvgConsumptionPer100km() { return avgConsumptionPer100km; }
}
