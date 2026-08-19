package com.company.shipment.shipment.dto;

import com.company.shipment.common.enums.ShipmentStatus;
import com.company.shipment.shipment.model.Shipment;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ShipmentResponse {

    private String id;

    private String trackingNumber;

    private String customerId;

    private String origin;

    private String destination;

    private ShipmentStatus shipmentStatus;

    private LocalDateTime createdDate;


    public static ShipmentResponse fromEntity(Shipment shipment){

        return ShipmentResponse.builder()
                .id(shipment.getId())
                .trackingNumber(shipment.getTrackingNumber())
                .customerId(shipment.getCustomerId())
                .origin(shipment.getOrigin())
                .destination(shipment.getDestination())
                .shipmentStatus(shipment.getShipmentStatus())
                .createdDate(shipment.getCreatedDate())
                .build();
    }
}
