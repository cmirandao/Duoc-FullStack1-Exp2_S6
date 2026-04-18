-- INSERCION DE DATOS BASE
INSERT INTO shipments (tracking_code, customer_name, product_name, created_at) VALUES ('TRK-001', 'Juan Pérez', 'Saco de Comida Gato 10kg', CURRENT_TIMESTAMP);
INSERT INTO shipments (tracking_code, customer_name, product_name, created_at) VALUES ('TRK-002', 'María González', 'Rascador Árbol Pro', CURRENT_TIMESTAMP);
INSERT INTO shipments (tracking_code, customer_name, product_name, created_at) VALUES ('TRK-003', 'Carlos Soto', 'Cama Ortopédica Perro', CURRENT_TIMESTAMP);
INSERT INTO shipments (tracking_code, customer_name, product_name, created_at) VALUES ('TRK-004', 'Ana Silva', 'Pack Juguetes Mordedores', CURRENT_TIMESTAMP);
INSERT INTO shipments (tracking_code, customer_name, product_name, created_at) VALUES ('TRK-005', 'Roberto Jara', 'Acuario Kit Inicial', CURRENT_TIMESTAMP);

-- Envío 1: Ya entregado en Las Condes
INSERT INTO shipment_logs (shipment_id, status, current_location, update_date) VALUES (1, 'PENDING', 'Bodega Central Quilicura', CURRENT_TIMESTAMP - INTERVAL '2' HOUR);
INSERT INTO shipment_logs (shipment_id, status, current_location, update_date) VALUES (1, 'IN_TRANSIT', 'Centro de Distribución Oriente', CURRENT_TIMESTAMP - INTERVAL '1' HOUR);
INSERT INTO shipment_logs (shipment_id, status, current_location, update_date) VALUES (1, 'DELIVERED', 'Domicilio Cliente - Las Condes', CURRENT_TIMESTAMP);

-- Envío 2: En tránsito
INSERT INTO shipment_logs (shipment_id, status, current_location, update_date) VALUES (2, 'PENDING', 'Bodega Central Quilicura', CURRENT_TIMESTAMP - INTERVAL '2' HOUR);
INSERT INTO shipment_logs (shipment_id, status, current_location, update_date) VALUES (2, 'IN_TRANSIT', 'Camión de reparto Sector Norte', CURRENT_TIMESTAMP - INTERVAL '1' HOUR);

-- Envío 3: Recién creado
INSERT INTO shipment_logs (shipment_id, status, current_location, update_date) VALUES (3, 'PENDING', 'Bodega Central Quilicura', CURRENT_TIMESTAMP - INTERVAL '2' HOUR);

-- Envío 4: En tránsito hacia Regiones
INSERT INTO shipment_logs (shipment_id, status, current_location, update_date) VALUES (4, 'PENDING', 'Bodega Central Quilicura', CURRENT_TIMESTAMP - INTERVAL '2' HOUR);
INSERT INTO shipment_logs (shipment_id, status, current_location, update_date) VALUES (4, 'IN_TRANSIT', 'Ruta 5 Sur - Kilómetro 150', CURRENT_TIMESTAMP - INTERVAL '1' HOUR);

-- Envío 5: Cancelado
INSERT INTO shipment_logs (shipment_id, status, current_location, update_date) VALUES (5, 'PENDING', 'Bodega Central Quilicura', CURRENT_TIMESTAMP - INTERVAL '1' HOUR);
INSERT INTO shipment_logs (shipment_id, status, current_location, update_date) VALUES (5, 'CANCELLED', 'Bodega Central - Producto sin stock', CURRENT_TIMESTAMP);
