package com.hms.hospital_management_system.controller;

import com.hms.hospital_management_system.model.Appointment;
import com.hms.hospital_management_system.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentRepository appointmentRepository;

    // CREATE
    @PostMapping
    public Appointment addAppointment(@RequestBody Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    // READ ALL
    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Long id) {
        return appointmentRepository.findById(id).orElse(null);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Appointment updateAppointment(
            @PathVariable Long id,
            @RequestBody Appointment newAppointment) {

        Appointment appointment =
                appointmentRepository.findById(id).orElse(null);

        if (appointment != null) {
            appointment.setPatientName(newAppointment.getPatientName());
            appointment.setDoctorName(newAppointment.getDoctorName());
            appointment.setAppointmentDate(newAppointment.getAppointmentDate());

            return appointmentRepository.save(appointment);
        }

        return null;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteAppointment(@PathVariable Long id) {
        appointmentRepository.deleteById(id);
    }

    // COUNT
    @GetMapping("/count")
    public long getAppointmentCount() {
        return appointmentRepository.count();
    }
}