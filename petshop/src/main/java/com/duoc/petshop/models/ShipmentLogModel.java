package com.duoc.petshop.models;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "shipment_logs")
public class ShipmentLogModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // * PENDING, IN_TRANSIT, DELIVERED, CANCELLED
    @NotBlank(message = "El estado del envio es obligatorio")
    @Pattern(regexp = "^(PENDING|IN_TRANSIT|DELIVERED|CANCELLED)$", 
         message = "El estado debe ser PENDING, IN_TRANSIT, DELIVERED o CANCELLED")
    private String status;

    @NotBlank(message = "La ubicación es obligatoria")
    private String currentLocation;

    @Column(name = "update_date", updatable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime updateDate;

    @PrePersist
    protected void onCreate() {
        this.updateDate = LocalDateTime.now();
    }

    @ManyToOne
    @JoinColumn(name = "shipment_id")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private ShipmentModel shipment;

    public Long getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public ShipmentModel getShipment() {
        return shipment;
    }

    public LocalDateTime getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(LocalDateTime updateDate) {
        this.updateDate = updateDate;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCurrentLocation(String currentLocation) {
        this.currentLocation = currentLocation;
    }

    public void setShipment(ShipmentModel shipment) {
        this.shipment = shipment;
    }

}
