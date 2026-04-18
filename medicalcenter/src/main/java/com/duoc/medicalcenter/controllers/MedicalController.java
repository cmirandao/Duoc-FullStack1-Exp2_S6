package com.duoc.medicalcenter.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import com.duoc.medicalcenter.dto.AppointmentRequestDTO;
import com.duoc.medicalcenter.models.AppointmentModel;
import com.duoc.medicalcenter.services.MedicalService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class MedicalController {
    @Autowired
    private MedicalService service;

    @PostMapping
    public ResponseEntity<AppointmentModel> createAppointment(@Valid @RequestBody AppointmentRequestDTO request) {
        return ResponseEntity.ok(service.createAppointment(request));
    }

    @PutMapping("/cancel/{id}")
    public ResponseEntity<AppointmentModel> cancelAppointment(@PathVariable Long id) {
        return ResponseEntity.ok(service.cancelAppointment(id));
    }

    @GetMapping("/availability")
    public ResponseEntity<List<LocalTime>> getAvailability(
            @RequestParam Long doctorId, 
            @RequestParam @DateTimeFormat(pattern = "dd/MM/yyyy") LocalDate date) {
        return ResponseEntity.ok(service.getAvailableSlots(doctorId, date));
    }

    // EXTRA: Obtener historial de citas medicas de un paciente por su RUT
    @GetMapping("/patient/{rut}")
    public ResponseEntity<List<AppointmentModel>> getPatientHistory(@PathVariable String rut) {
        return ResponseEntity.ok(service.getPatientHistory(rut));
    }
}
