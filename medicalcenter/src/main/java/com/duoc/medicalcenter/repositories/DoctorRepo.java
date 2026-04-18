package com.duoc.medicalcenter.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.duoc.medicalcenter.models.DoctorModel;

public interface DoctorRepo extends JpaRepository<DoctorModel, Long> {
}
