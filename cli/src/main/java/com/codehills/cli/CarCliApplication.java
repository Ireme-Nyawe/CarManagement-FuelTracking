package com.codehills.cli;

import com.codehills.dto.AddFuelRequest;
import com.codehills.dto.CreateCarRequest;
import com.codehills.dto.FuelStatsResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class CarCliApplication {

    private static final String BASE_URL = "http://localhost:8080/api/cars";
    private static final HttpClient client = HttpClient.newHttpClient();
    private static final ObjectMapper mapper = new ObjectMapper();
    private static final String commandsAvailable="create-car, add-fuel, fuel-stats";
    
    private static final String createCarFormat="--brand brand-value --model model-value --year year-value";
    private static final String addFuelFormat="--carId carId-value --liters litters-value --price price-value --odometer odmeter-value";
    

    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.out.println("No command provided. Use: "+commandsAvailable);
            return;
        }

        String command = args[0];
        switch (command) {
            case "create-car" -> handleCreateCar(args);
            case "add-fuel" -> handleAddFuel(args);
            case "fuel-stats" -> handleFuelStats(args);
            default -> System.out.println("Unknown command: " + command+"\nUse: "+commandsAvailable);
        }
    }

    private static void handleCreateCar(String[] args) throws Exception {
        String brand = null, model = null;
        int year = -1;

        for (int i = 1; i < args.length; i++) {
            switch (args[i]) {
                case "--brand" -> brand = args[++i];
                case "--model" -> model = args[++i];
                case "--year" -> year = Integer.parseInt(args[++i]);
            }
        }

        if (brand == null || model == null || year < 0) {
            System.out.println("Missing required parameters for create-car, \ncomply with format: "+createCarFormat);
            return;
        }

        CreateCarRequest carRequest = new CreateCarRequest(brand, model, year);
        String json = mapper.writeValueAsString(carRequest);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("Response: " + response.statusCode());
        System.out.println(response.body());
    }

    private static void handleAddFuel(String[] args) throws Exception {
        int carId = -1;
        double liters = -1, price = -1, odometer = -1;

        for (int i = 1; i < args.length; i++) {
            switch (args[i]) {
                case "--carId" -> carId = Integer.parseInt(args[++i]);
                case "--liters" -> liters = Double.parseDouble(args[++i]);
                case "--price" -> price = Double.parseDouble(args[++i]);
                case "--odometer" -> odometer = Double.parseDouble(args[++i]);
            }
        }

        if (carId < 0 || liters < 0 || price < 0 || odometer < 0) {
            System.out.println("Missing required parameters for add-fuel, \ncomply with format: "+addFuelFormat);
            return;
        }

        AddFuelRequest fuelRequest = new AddFuelRequest(carId, liters, price, odometer);
        String json = mapper.writeValueAsString(fuelRequest);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + carId + "/fuel"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("Response: " + response.statusCode());
        System.out.println(response.body());
    }

    private static void handleFuelStats(String[] args) throws Exception {
        int carId = -1;

        for (int i = 1; i < args.length; i++) {
            if ("--carId".equals(args[i])) {
                carId = Integer.parseInt(args[++i]);
            }
        }

        if (carId < 0) {
            System.out.println("Missing required parameter --carId for fuel-stats ");
            return;
        }

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + carId + "/fuel/stats"))
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            FuelStatsResponse stats = mapper.readValue(response.body(), FuelStatsResponse.class);
            System.out.println("Total fuel: " + stats.getTotalFuel() + " L");
            System.out.println("Total cost: " + stats.getTotalCost());
            System.out.println("Average consumption: " + stats.getAvgConsumptionPer100km() + " L/100km");
        } else {
            System.out.println("Error: " + response.statusCode());
            System.out.println(response.body());
        }
    }
}
