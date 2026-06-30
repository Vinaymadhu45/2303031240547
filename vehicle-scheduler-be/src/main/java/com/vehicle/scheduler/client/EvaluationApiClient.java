package com.vehicle.scheduler.client;

import com.vehicle.scheduler.dto.DepotResponse;
import com.vehicle.scheduler.dto.VehicleResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class EvaluationApiClient {

    @Autowired
    private RestTemplate restTemplate;

    private static final String DEPOT_URL =
            "http://4.224.186.213/evaluation-service/depots";

    private static final String VEHICLE_URL =
            "http://4.224.186.213/evaluation-service/vehicles";

    public DepotResponse getDepots(String token) {

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<DepotResponse> response =
                restTemplate.exchange(
                        DEPOT_URL,
                        HttpMethod.GET,
                        entity,
                        DepotResponse.class);

        return response.getBody();
    }

    public VehicleResponse getVehicles(String token) {

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<VehicleResponse> response =
                restTemplate.exchange(
                        VEHICLE_URL,
                        HttpMethod.GET,
                        entity,
                        VehicleResponse.class);

        return response.getBody();
    }
}