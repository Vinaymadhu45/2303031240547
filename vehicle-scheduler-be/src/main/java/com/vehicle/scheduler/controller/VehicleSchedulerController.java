package com.vehicle.scheduler.controller;

import com.vehicle.scheduler.dto.AuthRequest;
import com.vehicle.scheduler.service.AuthService;
import com.vehicle.scheduler.service.VehicleSchedulerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class VehicleSchedulerController {

    @Autowired
    private AuthService authService;

    @Autowired
    private VehicleSchedulerService schedulerService;

    @PostMapping("/schedule")
    public Object schedule(@RequestBody AuthRequest authRequest) {

        String token = authService.getAccessToken(authRequest);

        return schedulerService.scheduleVehicles(token);
    }
}