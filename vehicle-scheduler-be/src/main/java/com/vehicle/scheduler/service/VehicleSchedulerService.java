package com.vehicle.scheduler.service;

import com.vehicle.scheduler.algorithm.KnapsackScheduler;
import com.vehicle.scheduler.client.EvaluationApiClient;
import com.vehicle.scheduler.dto.DepotDto;
import com.vehicle.scheduler.dto.DepotResponse;
import com.vehicle.scheduler.dto.VehicleDto;
import com.vehicle.scheduler.dto.VehicleResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleSchedulerService {

    @Autowired
    private EvaluationApiClient apiClient;

    @Autowired
    private LoggingService loggingService;

    public List<VehicleDto> scheduleVehicles(String token) {

        loggingService.log(
                token,
                "backend",
                "info",
                "service",
                "Fetching depots"
        );

        DepotResponse depotResponse = apiClient.getDepots(token);

        loggingService.log(
                token,
                "backend",
                "info",
                "service",
                "Fetching vehicles"
        );

        VehicleResponse vehicleResponse = apiClient.getVehicles(token);

        DepotDto depot = depotResponse.getDepots().get(0);

        List<VehicleDto> vehicles = vehicleResponse.getVehicles();

        KnapsackScheduler scheduler = new KnapsackScheduler();

        List<VehicleDto> selected =
                scheduler.schedule(vehicles, depot.getMechanicHours());

        loggingService.log(
                token,
                "backend",
                "info",
                "service",
                "Vehicle scheduling completed"
        );

        return selected;
    }
}