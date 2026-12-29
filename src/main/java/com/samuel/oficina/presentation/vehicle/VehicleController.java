package com.samuel.oficina.presentation.vehicle;

import com.samuel.oficina.application.vehicle.RegisterVehicleUseCase;
import com.samuel.oficina.application.vehicle.FindVehicleByPlateUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Vehicles", description = "Vehicle registration and lookup")
@RestController
@RequestMapping("/vehicles")
public class VehicleController {
    private final RegisterVehicleUseCase registerVehicle;
    private final FindVehicleByPlateUseCase findByPlate;

    public VehicleController(RegisterVehicleUseCase registerVehicle, FindVehicleByPlateUseCase findByPlate) {
        this.registerVehicle = registerVehicle;
        this.findByPlate = findByPlate;
    }

    @Operation(summary = "Register a vehicle")
    @ApiResponse(responseCode = "201", description = "Vehicle registered")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RegisterVehicleResponse register(@RequestBody RegisterVehicleRequest request) {
        return new RegisterVehicleResponse(registerVehicle.execute(request.plate()));
    }

    @Operation(summary = "Find a vehicle by plate")
    @ApiResponse(responseCode = "200", description = "Vehicle found")
    @GetMapping("/{plate}")
    public VehicleResponse findByPlate(@PathVariable String plate) {
        return VehicleResponse.from(findByPlate.execute(plate));
    }
}
