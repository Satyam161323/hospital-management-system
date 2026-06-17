package com.hms.hospital_management_system.controller;

import com.hms.hospital_management_system.model.Doctor;
import com.hms.hospital_management_system.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    @Autowired
    private DoctorRepository doctorRepository;

    // CREATE
    @PostMapping
    public Doctor addDoctor(@RequestBody Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    // READ ALL
    @GetMapping
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id) {
        return doctorRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Doctor updateDoctor(@PathVariable Long id,
                               @RequestBody Doctor newDoctor) {

        Doctor doctor =
                doctorRepository.findById(id).orElse(null);

        if (doctor != null) {
            doctor.setName(newDoctor.getName());
            doctor.setSpecialization(newDoctor.getSpecialization());
            doctor.setPhone(newDoctor.getPhone());

            return doctorRepository.save(doctor);
        }

        return null;
    }
    // DELETE
    @DeleteMapping("/{id}")
    public void deleteDoctor(@PathVariable Long id) {
        doctorRepository.deleteById(id);
    }
    @GetMapping("/count")
    public long getDoctorCount() {
        return doctorRepository.count();
    }
}