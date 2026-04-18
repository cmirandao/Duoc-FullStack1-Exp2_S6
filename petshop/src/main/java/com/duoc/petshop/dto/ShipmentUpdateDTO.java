package com.duoc.petshop.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class ShipmentUpdateDTO {
    @NotBlank(message = "El estado es obligatorio")
    @Pattern(regexp = "^(PENDING|IN_TRANSIT|DELIVERED|CANCELLED)$", 
             message = "El estado debe ser PENDING, IN_TRANSIT, DELIVERED o CANCELLED")
    private String status;

    @NotBlank(message = "La ubicación actual (currentLocation) es obligatoria")
    private String currentLocation;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(String currentLocation) {
        this.currentLocation = currentLocation;
    }

}
