package com.duoc.medicalcenter.services;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.duoc.medicalcenter.dto.AppointmentRequestDTO;
import com.duoc.medicalcenter.models.AppointmentModel;
import com.duoc.medicalcenter.models.DoctorModel;
import com.duoc.medicalcenter.models.PatientModel;
import com.duoc.medicalcenter.repositories.AppointmentRepo;
import com.duoc.medicalcenter.repositories.DoctorRepo;
import com.duoc.medicalcenter.repositories.PatientRepo;

@Service
public class MedicalServiceImpl implements MedicalService {
    private static final Logger logger = LoggerFactory.getLogger(MedicalServiceImpl.class);

    @Autowired
    private AppointmentRepo appointmentRepo;
    @Autowired
    private PatientRepo patientRepo;
    @Autowired
    private DoctorRepo doctorRepo;

    @Override
    @Transactional
    public AppointmentModel createAppointment(AppointmentRequestDTO request) {
        logger.info("Procesando cita para RUT: {}", request.getPatientRut());

        DoctorModel doctor = doctorRepo.findById(request.getDoctorId())
            .orElseThrow(() -> new RuntimeException("El médico seleccionado no existe."));

        PatientModel patient = patientRepo.findByRut(request.getPatientRut())
            .orElseGet(() -> {
                logger.info("Creando nuevo perfil de paciente para RUT: {}", request.getPatientRut());
                PatientModel newPatient = new PatientModel();
                newPatient.setRut(request.getPatientRut());
                newPatient.setFirstName(request.getFirstName());
                newPatient.setLastNamePaternal(request.getLastNamePaternal());
                newPatient.setLastNameMaternal(request.getLastNameMaternal());
                newPatient.setBirthDate(request.getBirthDate());
                return patientRepo.save(newPatient);
            });

        // EVITAR DOBLE ASIGNACION DE UNA CITA MEDICA
        // Disponibilidad del doctor. Verifica si existe la cita, 
        // la hora, la fecha y su status (Si esta cancelada = esta disponible)
        if (appointmentRepo.existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(
                doctor.getId(), request.getAppointmentDate(), request.getAppointmentTime(), "CANCELLED")) {
            logger.warn("Choque de horario para el Dr. {}", doctor.getName());
            throw new RuntimeException("Horario no disponible para este especialista.");
        }

        // Verificacion de que el paciente no tome dos citas medicas al mismo tiempo
        if (appointmentRepo.existsByPatientIdAndAppointmentDateAndAppointmentTimeAndStatusNot(
                patient.getId(), request.getAppointmentDate(), request.getAppointmentTime(), "CANCELLED")) {
            logger.warn("Choque de horario para el paciente {}", patient.getRut());
            throw new RuntimeException("El paciente ya tiene una cita en ese horario.");
        }

        AppointmentModel appointment = new AppointmentModel();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setAppointmentDate(request.getAppointmentDate());
        appointment.setAppointmentTime(request.getAppointmentTime());
        appointment.setStatus("CONFIRMED");

        logger.info("Cita agendada exitosamente.");
        return appointmentRepo.save(appointment);
    }

    @Override
    public AppointmentModel cancelAppointment(Long appointmentId) {
        AppointmentModel appointment = appointmentRepo.findById(appointmentId)
            .orElseThrow(() -> new RuntimeException("Cita no encontrada."));
        appointment.setStatus("CANCELLED");
        logger.info("Cita ID {} cancelada.", appointmentId);
        return appointmentRepo.save(appointment);
    }

    // Verificar horas disponibles de un medico filtrando por fecha
    @Override
    public List<LocalTime> getAvailableSlots(Long doctorId, LocalDate date) {
        List<LocalTime> businessHours = new ArrayList<>();
        LocalTime time = LocalTime.of(9, 0);
        while (time.isBefore(LocalTime.of(17, 0))) {
            businessHours.add(time);
            time = time.plusMinutes(30);
        }

        List<AppointmentModel> occupied = appointmentRepo.findByDoctorIdAndAppointmentDateAndStatus(doctorId, date, "CONFIRMED");
        occupied.forEach(app -> businessHours.remove(app.getAppointmentTime()));
        return businessHours;
    }

    // EXTRA: Consulta historial del paciente verificando su RUT
    @Override
    public List<AppointmentModel> getPatientHistory(String rut) {
        logger.info("Consultando historial de citas para RUT: {}", rut);

        // 1. Validar que el paciente exista
        patientRepo.findByRut(rut)
            .orElseThrow(() -> new RuntimeException("Paciente con RUT " + rut + " no encontrado en los registros."));

        // 2. Retornar su historial ordenado
        List<AppointmentModel> history = appointmentRepo.findByPatientRutOrderByAppointmentDateDesc(rut);
        
        logger.info("Se encontraron {} citas para el RUT {}", history.size(), rut);
        return history;
    }
}
