package com.samuel.oficina.domain.vehicle;

import java.util.Optional;

public interface VehicleRepository {
    void save(Vehicle vehicle);

    Optional<Vehicle> findByPlate(LicensePlate plate);
}
