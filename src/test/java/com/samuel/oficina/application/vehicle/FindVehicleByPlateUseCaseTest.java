package com.samuel.oficina.application.vehicle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.samuel.oficina.domain.vehicle.LicensePlate;
import com.samuel.oficina.domain.vehicle.Vehicle;
import com.samuel.oficina.domain.vehicle.VehicleNotFoundException;
import com.samuel.oficina.infrastructure.persistence.InMemoryVehicleRepository;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class FindVehicleByPlateUseCaseTest {
    private final InMemoryVehicleRepository repository = new InMemoryVehicleRepository();
    private final FindVehicleByPlateUseCase useCase = new FindVehicleByPlateUseCase(repository);

    @Test
    void returnsTheVehicleWithThatPlate() {
        // Arrange: prepare the data
        var vehicle = new Vehicle(UUID.randomUUID(), new LicensePlate("ABC1D23"));
        repository.save(vehicle);
        repository.save(new Vehicle(UUID.randomUUID(), new LicensePlate("XYZ9876")));

        // Act: run the code being tested
        var found = useCase.execute("ABC1D23");

        // Assert: check the value
        assertEquals(vehicle.getId(), found.getId());
    }

    @Test
    void failsWhenNoVehicleHasThatPlate() {
        assertThrows(VehicleNotFoundException.class, () -> useCase.execute("ABC1D23"));
    }

}