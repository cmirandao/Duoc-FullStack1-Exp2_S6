package com.duoc.petshop.dto;

import jakarta.validation.constraints.NotBlank;

public class ShipmentCreateDTO {
    @NotBlank(message = "El código de seguimiento (Tracking Code) es obligatorio")
    private String trackingCode;

    @NotBlank(message = "El nombre del cliente es obligatorio")
    private String customerName;

    @NotBlank(message = "El nombre del producto es obligatorio")
    private String productName;

    public String getTrackingCode() {
        return trackingCode;
    }

    public void setTrackingCode(String trackingCode) {
        this.trackingCode = trackingCode;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

}
