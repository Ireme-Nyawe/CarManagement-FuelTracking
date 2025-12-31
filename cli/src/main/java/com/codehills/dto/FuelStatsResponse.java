package com.codehills.dto;

public class FuelStatsResponse {
    private double totalFuel;
    private double totalCost;
    private double avgConsumptionPer100km;

    public FuelStatsResponse() {}

    public FuelStatsResponse(double totalFuel, double totalCost, double avgConsumption) {
        this.totalFuel = totalFuel;
        this.totalCost = totalCost;
        this.avgConsumptionPer100km = avgConsumption;
    }

	public double getTotalFuel() {
		return totalFuel;
	}

	public void setTotalFuel(double totalFuel) {
		this.totalFuel = totalFuel;
	}

	public double getTotalCost() {
		return totalCost;
	}

	public void setTotalCost(double totalCost) {
		this.totalCost = totalCost;
	}

	public double getAvgConsumptionPer100km() {
		return avgConsumptionPer100km;
	}

	public void setAvgConsumptionPer100km(double avgConsumptionPer100km) {
		this.avgConsumptionPer100km = avgConsumptionPer100km;
	}
    

}
