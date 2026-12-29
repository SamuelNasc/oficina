package com.samuel.oficina.infrastructure.persistence;

import com.samuel.oficina.domain.vehicle.*;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryVehicleRepository implements VehicleRepository {
    private final Map<UUID, Vehicle> vehicles = new ConcurrentHashMap<>();

    @Override
    public void save(Vehicle vehicle) {
        vehicles.put(vehicle.getId(), vehicle);
    }

    @Override
    public Optional<Vehicle> findByPlate(LicensePlate plate) {
        return vehicles.values().stream()
                .filter(v -> v.getPlate().equals(plate))
                .findFirst();
    }

}
