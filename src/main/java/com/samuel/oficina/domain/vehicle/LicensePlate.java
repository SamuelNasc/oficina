package com.samuel.oficina.domain.vehicle;

public record LicensePlate(String value) {
   public LicensePlate {
      if (value == null || !value.matches("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}")) {
         throw new IllegalArgumentException("Invalid licence plate");
      }
   }
}
