package com.samuel.oficina.application.vehicle;

import com.samuel.oficina.domain.vehicle.*;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class RegisterVehicleUseCase {
    private final VehicleRepository repository;

    public RegisterVehicleUseCase(VehicleRepository repository) {
        this.repository = repository;
    }

    public UUID execute(String plate) {
        var vehicle = new Vehicle(UUID.randomUUID(), new LicensePlate(plate));
        repository.save(vehicle);
        return vehicle.getId();
    }

}
