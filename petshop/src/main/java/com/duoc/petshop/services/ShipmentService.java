package com.duoc.petshop.services;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.duoc.petshop.models.ShipmentLogModel;
import com.duoc.petshop.models.ShipmentModel;

public interface ShipmentService {
    List<Map<String, Object>> getAll();
    Optional<ShipmentModel> getShipmentById(Long id);
    ShipmentModel newShipment(ShipmentModel shipment);
    ShipmentModel updateStatus(Long id, ShipmentLogModel newLog);
}
