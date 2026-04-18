package com.duoc.medicalcenter.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.duoc.medicalcenter.models.PatientModel;
import java.util.Optional;

public interface PatientRepo extends JpaRepository<PatientModel, Long> {
    // EXTRA: Consulta historial del paciente verificando su RUT
    Optional<PatientModel> findByRut(String rut);
}
