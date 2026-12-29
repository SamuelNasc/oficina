package com.samuel.oficina.presentation.vehicle;

import io.swagger.v3.oas.annotations.media.Schema;

public record RegisterVehicleRequest(
        @Schema(description = "Old or Mercosul format, no hyphen", example = "ABC1D23") String plate) {
}
