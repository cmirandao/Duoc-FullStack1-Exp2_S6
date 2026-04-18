-- 1. POBLAR MÉDICOS (Asumimos que los IDs se generarán del 1 al 5)
INSERT INTO doctors (name, specialty) VALUES ('Dr. Juan Arriagada', 'Cardiología');
INSERT INTO doctors (name, specialty) VALUES ('Dra. Ana Muñoz', 'Pediatría');
INSERT INTO doctors (name, specialty) VALUES ('Dr. Carlos Soto', 'Dermatología');
INSERT INTO doctors (name, specialty) VALUES ('Dra. María González', 'Neurología');
INSERT INTO doctors (name, specialty) VALUES ('Dr. Roberto Jara', 'Traumatología');

-- 2. POBLAR PACIENTES (Usando TO_DATE para garantizar la compatibilidad en Oracle)
INSERT INTO patients (rut, first_name, last_name_paternal, last_name_maternal, birth_date) 
VALUES ('11111111-1', 'Pedro', 'Pérez', 'Silva', TO_DATE('1985-05-20', 'YYYY-MM-DD'));

INSERT INTO patients (rut, first_name, last_name_paternal, last_name_maternal, birth_date) 
VALUES ('22222222-2', 'Laura', 'Gómez', 'Rojas', TO_DATE('1990-10-15', 'YYYY-MM-DD'));

INSERT INTO patients (rut, first_name, last_name_paternal, last_name_maternal, birth_date) 
VALUES ('33333333-3', 'Diego', 'Tapia', 'Molina', TO_DATE('2005-03-08', 'YYYY-MM-DD'));

INSERT INTO patients (rut, first_name, last_name_paternal, last_name_maternal, birth_date) 
VALUES ('44444444-4', 'Camila', 'Vargas', 'Pinto', TO_DATE('1978-11-30', 'YYYY-MM-DD'));

INSERT INTO patients (rut, first_name, last_name_paternal, last_name_maternal, birth_date) 
VALUES ('55555555-5', 'Andrés', 'Lagos', 'Castro', TO_DATE('1995-07-22', 'YYYY-MM-DD'));

-- 3. POBLAR CITAS MÉDICAS (Usando TO_DATE para fechas y TO_TIMESTAMP para horas)
-- Cita 1: Paciente 1 con Dr. 1 (Confirmada)
INSERT INTO appointments (patient_id, doctor_id, appointment_date, appointment_time, status) 
VALUES (1, 1, TO_DATE('2026-04-20', 'YYYY-MM-DD'), TO_TIMESTAMP('09:00:00', 'HH24:MI:SS'), 'CONFIRMED');

-- Cita 2: Paciente 2 con Dra. 2 (Confirmada)
INSERT INTO appointments (patient_id, doctor_id, appointment_date, appointment_time, status) 
VALUES (2, 2, TO_DATE('2026-04-20', 'YYYY-MM-DD'), TO_TIMESTAMP('10:30:00', 'HH24:MI:SS'), 'CONFIRMED');

-- Cita 3: Paciente 3 con Dr. 3 (Cancelada)
INSERT INTO appointments (patient_id, doctor_id, appointment_date, appointment_time, status) 
VALUES (3, 3, TO_DATE('2026-04-21', 'YYYY-MM-DD'), TO_TIMESTAMP('15:00:00', 'HH24:MI:SS'), 'CANCELLED');

-- Cita 4: Paciente 4 con Dra. 4 (Confirmada)
INSERT INTO appointments (patient_id, doctor_id, appointment_date, appointment_time, status) 
VALUES (4, 4, TO_DATE('2026-04-22', 'YYYY-MM-DD'), TO_TIMESTAMP('11:00:00', 'HH24:MI:SS'), 'CONFIRMED');

-- Cita 5: Paciente 1 con Dr. 5 (Otra cita para el mismo paciente 1)
INSERT INTO appointments (patient_id, doctor_id, appointment_date, appointment_time, status) 
VALUES (1, 5, TO_DATE('2026-04-25', 'YYYY-MM-DD'), TO_TIMESTAMP('16:30:00', 'HH24:MI:SS'), 'CONFIRMED');