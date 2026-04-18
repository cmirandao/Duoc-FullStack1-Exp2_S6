package com.duoc.petshop.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.duoc.petshop.models.ShipmentModel;

public interface ShipmentRepo extends JpaRepository<ShipmentModel, Long> {
    // * Busqueda de todos los envios mostrando solo el ultimo estado
    @Query(value = "SELECT s.id, s.tracking_code, s.product_name, l.status, l.current_location, " +
            "TO_CHAR(l.update_date, 'YYYY-MM-DD HH24:MI:SS') " +
            "FROM shipments s " +
            "JOIN shipment_logs l ON s.id = l.shipment_id " +
            "WHERE l.id IN (SELECT MAX(id) FROM shipment_logs GROUP BY shipment_id)", nativeQuery = true)
    List<Object[]> findLatestShipmentStatus();

    // * Busca por codigo de envio
    Optional<ShipmentModel> findByTrackingCode(String trackingCode);

    // * Si el codigo del envio ya existe devuelve true
    boolean existsByTrackingCode(String trackingCode);
}
