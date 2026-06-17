package com.hms.hospital_management_system.controller;

import com.hms.hospital_management_system.model.Appointment;
import com.hms.hospital_management_system.model.Doctor;
import com.hms.hospital_management_system.model.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Controller
public class PageController {

    @Autowired
    private RestTemplate restTemplate;

    private final String API_URL = "http://localhost:8080/api/patients";
    private final String DOCTOR_API_URL = "http://localhost:8080/api/doctors";
    private final String APPOINTMENT_API_URL =
            "http://localhost:8080/api/appointments";
    // HOME PAGE
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // LOGIN PAGE (Handled by Spring Security)
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // DASHBOARD
    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        Long patientCount =
            restTemplate.getForObject(
                "http://localhost:8080/api/patients/count",
                Long.class);

        Long doctorCount =
            restTemplate.getForObject(
                "http://localhost:8080/api/doctors/count",
                Long.class);
        
        Long appointmentCount =
                restTemplate.getForObject(
                        "http://localhost:8080/api/appointments/count",
                        Long.class);

        model.addAttribute("appointmentCount", appointmentCount);

        model.addAttribute("patientCount", patientCount);
        model.addAttribute("doctorCount", doctorCount);

        return "dashboard";
    }
    // PATIENT LIST
    @GetMapping("/patients")
    public String patientsPage(Model model) {

        Patient[] response = restTemplate.getForObject(API_URL, Patient[].class);

        List<Patient> patients = (response != null)
                ? Arrays.asList(response)
                : List.of();

        model.addAttribute("patients", patients);

        return "patients";
    }

    // ADD PATIENT
    @PostMapping("/patients/add")
    public String addPatient(@ModelAttribute Patient patient) {

        restTemplate.postForObject(API_URL, patient, Patient.class);

        return "redirect:/patients";
    }

    // EDIT PATIENT
    @GetMapping("/patients/edit/{id}")
    public String editPatient(@PathVariable Long id, Model model) {

        Patient patient = restTemplate.getForObject(API_URL + "/" + id, Patient.class);

        model.addAttribute("patient", patient);

        return "edit_patient";
    }

    // UPDATE PATIENT
    @PostMapping("/patients/update")
    public String updatePatient(@ModelAttribute Patient patient) {

        restTemplate.put(API_URL + "/" + patient.getId(), patient);

        return "redirect:/patients";
    }

    // DELETE PATIENT
    @GetMapping("/patients/delete/{id}")
    public String deletePatient(@PathVariable Long id) {

        restTemplate.delete(API_URL + "/" + id);

        return "redirect:/patients";
    }
    
 // DOCTOR LIST
    @GetMapping("/doctors")
    public String doctorsPage(Model model) {

        Doctor[] response =
                restTemplate.getForObject(DOCTOR_API_URL, Doctor[].class);

        List<Doctor> doctors =
                (response != null) ? Arrays.asList(response) : List.of();

        model.addAttribute("doctors", doctors);

        return "doctors";
    }

    // ADD DOCTOR
    @PostMapping("/doctors/add")
    public String addDoctor(@ModelAttribute Doctor doctor) {

        restTemplate.postForObject(
                DOCTOR_API_URL,
                doctor,
                Doctor.class
        );

        return "redirect:/doctors";
    }
    
    // EDIT DOCTOR
    @GetMapping("/doctors/edit/{id}")
    public String editDoctor(@PathVariable Long id, Model model) {

        Doctor doctor =
                restTemplate.getForObject(
                        DOCTOR_API_URL + "/" + id,
                        Doctor.class
                );

        model.addAttribute("doctor", doctor);

        return "edit_doctor";
    }
    
    //UPDATE DOCTOR
    @PostMapping("/doctors/update")
    public String updateDoctor(@ModelAttribute Doctor doctor) {

        restTemplate.put(
                DOCTOR_API_URL + "/" + doctor.getId(),
                doctor
        );

        return "redirect:/doctors";
    }
    
    // DELETE DOCTOR
    
    @GetMapping("/doctors/delete/{id}")
    public String deleteDoctor(@PathVariable Long id) {

        restTemplate.delete(DOCTOR_API_URL + "/" + id);

        return "redirect:/doctors";
    }
    
    
    @GetMapping("/appointments")
    public String appointmentsPage(Model model) {

        Appointment[] response =
                restTemplate.getForObject(
                        APPOINTMENT_API_URL,
                        Appointment[].class
                );

        List<Appointment> appointments =
                (response != null)
                        ? Arrays.asList(response)
                        : List.of();

        model.addAttribute("appointments", appointments);

        return "appointments";
    }

     //Add Appointment Method
    @PostMapping("/appointments/add")
    public String addAppointment(
            @ModelAttribute Appointment appointment) {

        restTemplate.postForObject(
                APPOINTMENT_API_URL,
                appointment,
                Appointment.class
        );

        return "redirect:/appointments";
    }
    
    @GetMapping("/appointments/edit/{id}")
    public String editAppointment(@PathVariable Long id,
                                  Model model) {

        Appointment appointment =
                restTemplate.getForObject(
                        APPOINTMENT_API_URL + "/" + id,
                        Appointment.class);

        model.addAttribute("appointment", appointment);

        return "edit_appointment";
    }
    
    @PostMapping("/appointments/update")
    public String updateAppointment(
            @ModelAttribute Appointment appointment) {

        restTemplate.put(
                APPOINTMENT_API_URL + "/" + appointment.getId(),
                appointment);

        return "redirect:/appointments";
    }
    
    @GetMapping("/appointments/delete/{id}")
    public String deleteAppointment(@PathVariable Long id) {

        restTemplate.delete(
                APPOINTMENT_API_URL + "/" + id);

        return "redirect:/appointments";
    }
    
    // LOGOUT (Spring Security handles session)
    @GetMapping("/logout")
    public String logout() {
        return "redirect:/login";
    }
}