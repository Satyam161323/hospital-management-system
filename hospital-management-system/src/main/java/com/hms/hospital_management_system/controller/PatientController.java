package com.hms.hospital_management_system.controller;

import com.hms.hospital_management_system.model.Patient;
import com.hms.hospital_management_system.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    @Autowired
    private PatientRepository patientRepository;

    // 1. CREATE PATIENT
    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        return patientRepository.save(patient);
    }

    // 2. GET ALL PATIENTS
    @GetMapping
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // 3. GET PATIENT BY ID
    @GetMapping("/{id}")
    public Patient getById(@PathVariable Long id) {
        return patientRepository.findById(id).orElse(null);
    }

    // 4. UPDATE PATIENT
    @PutMapping("/{id}")
    public Patient updatePatient(@PathVariable Long id,
                                 @RequestBody Patient newData) {

        return patientRepository.findById(id)
                .map(p -> {
                    p.setName(newData.getName());
                    p.setAge(newData.getAge());
                    p.setDisease(newData.getDisease());
                    return patientRepository.save(p);
                })
                .orElse(null);
    }

    // 5. DELETE PATIENT
    @DeleteMapping("/{id}")
    public void deletePatient(@PathVariable Long id) {
        patientRepository.deleteById(id);
    }
    
    @GetMapping("/count")
    public long getPatientCount() {
        return patientRepository.count();
    }
}