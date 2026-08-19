package com.company.shipment.shipment.model;

import com.company.shipment.common.enums.ShipmentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "shipments")
public class Shipment {

    @Id
    private String id;

    private String trackingNumber;

    private String customerId;

    private String origin;

    private String destination;

    private ShipmentStatus shipmentStatus;

    private LocalDateTime createdDate;
}
