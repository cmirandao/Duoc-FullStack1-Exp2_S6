package com.duoc.petshop.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.duoc.petshop.models.ShipmentLogModel;
import com.duoc.petshop.models.ShipmentModel;
import com.duoc.petshop.repositories.ShipmentRepo;

@Service
public class ShipmentServiceImpl implements ShipmentService {
    private static final Logger logger = LoggerFactory.getLogger(ShipmentServiceImpl.class);

    @Autowired
    private ShipmentRepo repository;

    @Override
    public List<Map<String, Object>> getAll() {
        List<Object[]> results = repository.findLatestShipmentStatus();
        List<Map<String, Object>> formattedResults = new ArrayList<>();

        for (Object[] row : results) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", row[0]);
            map.put("tracking_code", row[1]);
            map.put("product_name", row[2]);
            map.put("status", row[3]);
            map.put("current_location", row[4]);
            if (row[5] != null) {
                String dateStr = row[5].toString();
                if (dateStr.contains(".")) {
                    dateStr = dateStr.split("\\.")[0];
                }
                map.put("update_date", dateStr);
            } else {
                map.put("update_date", null);
            }
            formattedResults.add(map);
        }

        return formattedResults;
    }

    @Override
    public Optional<ShipmentModel> getShipmentById(Long id) {
        return repository.findById(id);
    }

    @Override
    public ShipmentModel newShipment(ShipmentModel shipment) {
        logger.info("Registrando nuevo envío para el cliente: {}", shipment.getCustomerName());
        try {
            ShipmentLogModel initialLog = new ShipmentLogModel();

            /* 
            * Validacion para evitar codigo de envio duplicado 
            */
            if (repository.existsByTrackingCode(shipment.getTrackingCode())) {
                logger.warn("Intento de creación fallido: El código {} ya existe.", shipment.getTrackingCode());
                throw new RuntimeException("El código de seguimiento '" + shipment.getTrackingCode()
                        + "' ya se encuentra registrado en el sistema.");
            }

            /*
             * Se establece relación bidireccional para que el nuevo registro tenga como
             * registro inicial en history el status PENDING
             */

            initialLog.setStatus("PENDING");
            initialLog.setCurrentLocation("Bodega Central Quilicura");
            initialLog.setShipment(shipment);

            if (shipment.getHistory() == null) {
                shipment.setHistory(new ArrayList<>());
            }
            shipment.getHistory().add(initialLog);

            logger.info("Creando envío {} con estado inicial PENDING", shipment.getTrackingCode());
            return repository.save(shipment);
        } catch (Exception e) {
            logger.error("Error al guardar el envío: {}", e.getMessage());
            throw e;
        }
    }

    @Override
    public ShipmentModel updateStatus(Long id, ShipmentLogModel newLog) {
        logger.info("Actualizando estado para el envío ID: {}", id);
        return repository.findById(id)
                .map(shipment -> {
                    newLog.setShipment(shipment);
                    shipment.getHistory().add(newLog);
                    logger.info("Nuevo estado '{}' agregado a tracking: {}", newLog.getStatus(),
                            shipment.getTrackingCode());
                    return repository.save(shipment);
                })
                .orElseThrow(() -> {
                    logger.warn("Intento fallido de actualizar: Envío ID {} no existe", id);
                    return new RuntimeException("Envío no encontrado");
                });
    }

}
