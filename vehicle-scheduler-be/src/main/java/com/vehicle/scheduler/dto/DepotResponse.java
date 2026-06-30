package com.vehicle.scheduler.dto;

import lombok.Data;

import java.util.List;

@Data
public class DepotResponse {

    private List<DepotDto> depots;
}