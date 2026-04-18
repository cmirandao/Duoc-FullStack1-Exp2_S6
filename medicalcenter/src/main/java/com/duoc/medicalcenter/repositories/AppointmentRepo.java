package com.duoc.medicalcenter.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.duoc.medicalcenter.models.AppointmentModel;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface AppointmentRepo extends JpaRepository<AppointmentModel,Long> {
// Metodos para ver la disponibilidad del doctor. Verifica si existe la cita, 
// la hora, la fecha y su status (Si esta cancelada = esta disponible)
    boolean existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(
            Long doctorId, LocalDate date, LocalTime time, String status);

// Verificacion de que el paciente no tome dos citas medicas al mismo tiempo
    boolean existsByPatientIdAndAppointmentDateAndAppointmentTimeAndStatusNot(
            Long patientId, LocalDate date, LocalTime time, String status);

// Verificar horas disponibles de un medico filtrando por fecha
    List<AppointmentModel> findByDoctorIdAndAppointmentDateAndStatus(
            Long doctorId, LocalDate date, String sFtatus);

// EXTRA: Buscar todas las citas de un paciente por su RUT y ordenarlas por fecha descendente
    List<AppointmentModel> findByPatientRutOrderByAppointmentDateDesc(String rut);
}
