package com.samuel.oficina.domain.vehicle;

import java.util.UUID;

public class Vehicle {
    private final UUID id;
    private final LicensePlate plate;

    public Vehicle(UUID id, LicensePlate plate) {
        this.id = id;
        this.plate = plate;
    }

    public UUID getId() {
        return id;
    }

    public LicensePlate getPlate() {
        return plate;
    }
}
