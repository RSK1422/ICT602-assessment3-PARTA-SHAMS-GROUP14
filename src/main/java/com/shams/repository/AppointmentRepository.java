package com.shams.repository;

import com.shams.domain.model.Appointment;
import com.shams.domain.model.Doctor;
import com.shams.domain.model.Patient;
import java.util.*;
import java.util.stream.Collectors;

public class AppointmentRepository {
    private final Map<String, Appointment> appointments = new HashMap<>();
    
    public void save(Appointment appointment) {
        appointments.put(appointment.getAppointmentId(), appointment);
        System.out.println("Saved appointment: " + appointment.getAppointmentId());
    }
    
    public Appointment findById(String appointmentId) {
        return appointments.get(appointmentId);
    }
    
    public void update(Appointment appointment) {
        appointments.put(appointment.getAppointmentId(), appointment);
        System.out.println("Updated appointment: " + appointment.getAppointmentId());
    }
    
    public List<Appointment> findByDoctor(Doctor doctor) {
        return appointments.values().stream()
            .filter(apt -> apt.getDoctor().equals(doctor))
            .collect(Collectors.toList());
    }
    
    public List<Appointment> findByPatient(Patient patient) {
        return appointments.values().stream()
            .filter(apt -> apt.getPatient().equals(patient))
            .collect(Collectors.toList());
    }
    
    public List<Appointment> findAll() {
        return new ArrayList<>(appointments.values());
    }
}