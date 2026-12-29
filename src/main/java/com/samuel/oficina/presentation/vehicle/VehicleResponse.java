package com.samuel.oficina.presentation.vehicle;

import java.util.UUID;

import com.samuel.oficina.domain.vehicle.Vehicle;

public record VehicleResponse(UUID id, String plate) {

    public static VehicleResponse from(Vehicle vehicle) {
        return new VehicleResponse(vehicle.getId(), vehicle.getPlate().value());
    }

}
