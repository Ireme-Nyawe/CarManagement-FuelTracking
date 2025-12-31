package com.codehills.carmanagement.config;

import com.codehills.carmanagement.servlet.FuelStatsServlet;
import com.codehills.carmanagement.service.CarService;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ServletConfig {

    private final CarService carService;

    public ServletConfig(CarService carService) {
        this.carService = carService;
    }

    @Bean
    public ServletRegistrationBean<FuelStatsServlet> fuelStatsServlet() {
        ServletRegistrationBean<FuelStatsServlet> bean =
                new ServletRegistrationBean<>(new FuelStatsServlet(carService), "/servlet/fuel-stats");
        return bean;
    }
}
