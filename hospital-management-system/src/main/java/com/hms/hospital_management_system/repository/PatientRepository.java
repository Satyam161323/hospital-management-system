package com.hms.hospital_management_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hms.hospital_management_system.model.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {

	
}
