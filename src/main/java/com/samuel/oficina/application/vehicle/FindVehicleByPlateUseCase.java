package com.samuel.oficina.application.vehicle;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.samuel.oficina.domain.vehicle.LicensePlate;
import com.samuel.oficina.domain.vehicle.Vehicle;
import com.samuel.oficina.domain.vehicle.VehicleRepository;
import com.samuel.oficina.domain.vehicle.VehicleNotFoundException;

@Service
public class FindVehicleByPlateUseCase {
    private final VehicleRepository repository;

    public FindVehicleByPlateUseCase(VehicleRepository repository) {
        this.repository = repository;
    }

    public Vehicle execute(String plate) {
        var licensePlate = new LicensePlate(plate);

        return repository.findByPlate(licensePlate)
                .orElseThrow(() -> new VehicleNotFoundException(licensePlate));
    }

}
