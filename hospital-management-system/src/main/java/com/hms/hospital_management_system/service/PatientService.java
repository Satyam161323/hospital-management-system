package com.hms.hospital_management_system.service;

import com.hms.hospital_management_system.model.Patient;
import com.hms.hospital_management_system.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    // ADD PATIENT
    public void addPatient(Patient patient) {
        patientRepository.save(patient);
    }

    // GET ALL PATIENTS
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // DELETE PATIENT
    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }
}