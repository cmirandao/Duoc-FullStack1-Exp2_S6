package com.duoc.medicalcenter.models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "patients")
public class PatientModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El RUT es obligatorio")
    @Pattern(regexp = "^[0-9]+-[0-9kK]{1}$", message = "El formato del RUT es inválido")
    @Column(unique = true, nullable = false)
    private String rut; // Formato esperado: 12345678-9

    @NotBlank(message = "El Nombre es obligatorio")
    private String firstName;
    @NotBlank(message = "El Apellido Paterno es obligatorio")
    private String lastNamePaternal;
    @NotBlank(message = "El Apellido Materno es obligatorio")
    private String lastNameMaternal;

    @NotNull(message = "La fecha de nacieminto es obligatoria (DD/MM/YYYY)")
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate birthDate;

    //Creacion del historial de citas medicas de un paciente
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AppointmentModel> history = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastNamePaternal() {
        return lastNamePaternal;
    }

    public void setLastNamePaternal(String lastNamePaternal) {
        this.lastNamePaternal = lastNamePaternal;
    }

    public String getLastNameMaternal() {
        return lastNameMaternal;
    }

    public void setLastNameMaternal(String lastNameMaternal) {
        this.lastNameMaternal = lastNameMaternal;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public List<AppointmentModel> getHistory() {
        return history;
    }

    public void setHistory(List<AppointmentModel> history) {
        this.history = history;
    }

}
