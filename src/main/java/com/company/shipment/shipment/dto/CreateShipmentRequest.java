package com.company.shipment.shipment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateShipmentRequest {

    @NotBlank(message = "Tracking number is required")
    @Size(max = 50, message = "Tracking number cannot exceed 50 characters")
    private String trackingNumber;

    @NotBlank(message = "Customer ID is required")
    private String customerId;

    @NotBlank(message = "Origin is required")
    private String origin;

    @NotBlank(message = "Destination is required")
    private String destination;
}
