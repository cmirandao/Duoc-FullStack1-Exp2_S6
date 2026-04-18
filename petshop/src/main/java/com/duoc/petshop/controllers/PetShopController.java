package com.duoc.petshop.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import com.duoc.petshop.dto.ShipmentCreateDTO;
import com.duoc.petshop.dto.ShipmentUpdateDTO;
import com.duoc.petshop.models.ShipmentLogModel;
import com.duoc.petshop.models.ShipmentModel;
import com.duoc.petshop.services.ShipmentService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/petshop")
@CrossOrigin(origins = "*") // * Permite peticiones desde Postman
public class PetShopController {
        @Autowired
        private ShipmentService service;

        // * Obtener todos los envios (solo el ultimo estado)
        @GetMapping
        public List<Map<String, Object>> getAll() {
                return service.getAll();
        }

        // * Obtener por id de envio
        @GetMapping("/{id}")
        public ResponseEntity<ShipmentModel> getShipmentById(@PathVariable Long id) {
                return service.getShipmentById(id)
                                .map(ResponseEntity::ok)
                                .orElse(ResponseEntity.notFound().build());
        }

        // * Crea un nuevo envio
        @PostMapping("/create")
        public ResponseEntity<ShipmentModel> createShipment(@Valid @RequestBody ShipmentCreateDTO request) {
                ShipmentModel shipment = new ShipmentModel();
                shipment.setTrackingCode(request.getTrackingCode());
                shipment.setCustomerName(request.getCustomerName());
                shipment.setProductName(request.getProductName());
                return ResponseEntity.ok(service.newShipment(shipment));
        }

        // * Actualiza el estado del envio añadiendolo a la lista del historial
        @PutMapping("/update/{id}")
        public ResponseEntity<ShipmentModel> updateShipment(
                        @PathVariable Long id,
                        @Valid @RequestBody ShipmentUpdateDTO request) {
                ShipmentLogModel newLog = new ShipmentLogModel();
                newLog.setStatus(request.getStatus());
                newLog.setCurrentLocation(request.getCurrentLocation());
                return ResponseEntity.ok(service.updateStatus(id, newLog));
        }

}
