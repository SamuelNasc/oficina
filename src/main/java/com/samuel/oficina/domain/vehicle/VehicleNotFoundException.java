package com.samuel.oficina.domain.vehicle;

public class VehicleNotFoundException extends RuntimeException {
    public VehicleNotFoundException(LicensePlate plate) {
        super("Vehicle not found: " + plate.value());
    }

}
