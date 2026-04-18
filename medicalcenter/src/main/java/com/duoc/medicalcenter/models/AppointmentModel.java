package com.duoc.medicalcenter.models;

import java.time.LocalDate;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "appointments")
public class AppointmentModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "La fecha de la cita es obligatoria (DD/MM/YYYY)")
    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(name = "appointment_date", nullable = false)
    private LocalDate appointmentDate;

    @NotNull(message = "La hora es obligatoria (HH:mm)")
    @JsonFormat(pattern = "HH:mm")
    @Column(name = "appointment_time", nullable = false)
    private LocalTime appointmentTime;

    // Ej: CONFIRMED, CANCELLED
    @Column(nullable = false)
    private String status;

    // Muchas citas pertenecen a un paciente
    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY) // Evita bucle infinito en el JSON
    private PatientModel patient;

    // Muchas citas son atendidas por un médico
    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    private DoctorModel doctor;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public LocalTime getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(LocalTime appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public PatientModel getPatient() {
        return patient;
    }

    public void setPatient(PatientModel patient) {
        this.patient = patient;
    }

    public DoctorModel getDoctor() {
        return doctor;
    }

    public void setDoctor(DoctorModel doctor) {
        this.doctor = doctor;
    }
}
