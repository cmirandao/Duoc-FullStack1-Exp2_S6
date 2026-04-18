package com.duoc.medicalcenter.services;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import com.duoc.medicalcenter.dto.AppointmentRequestDTO;
import com.duoc.medicalcenter.models.AppointmentModel;

public interface MedicalService {
    AppointmentModel createAppointment(AppointmentRequestDTO request);
    AppointmentModel cancelAppointment(Long appointmentId);
    List<LocalTime> getAvailableSlots(Long doctorId, LocalDate date);
    // EXTRA: Obtener historial de paciente
    List<AppointmentModel> getPatientHistory(String rut);
}
