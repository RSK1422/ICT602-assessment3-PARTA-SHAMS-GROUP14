package com.shams.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Appointment {
    private final String appointmentId;
    private final Patient patient;
    private final Doctor doctor;
    private LocalDateTime appointmentDateTime;
    private int durationMinutes;
    private AppointmentStatus status;
    private String reason;
    
    public Appointment(Patient patient, Doctor doctor, LocalDateTime appointmentDateTime, 
                      int durationMinutes, String reason) {
        this.appointmentId = "APT_" + UUID.randomUUID().toString().substring(0, 8);
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentDateTime = appointmentDateTime;
        this.durationMinutes = durationMinutes;
        this.reason = reason;
        this.status = AppointmentStatus.CONFIRMED;
    }
    
    // Getters
    public String getAppointmentId() { return appointmentId; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public LocalDateTime getAppointmentDateTime() { return appointmentDateTime; }
    public int getDurationMinutes() { return durationMinutes; }
    public AppointmentStatus getStatus() { return status; }
    public String getReason() { return reason; }
    
    // Business methods
    public void reschedule(LocalDateTime newDateTime) {
        if (status != AppointmentStatus.CONFIRMED) {
            throw new IllegalStateException("Only confirmed appointments can be rescheduled");
        }
        this.appointmentDateTime = newDateTime;
        System.out.println("Appointment rescheduled to: " + newDateTime);
    }
    
    public void cancel() {
        this.status = AppointmentStatus.CANCELLED;
        System.out.println("Appointment cancelled: " + appointmentId);
    }
    
    public void complete() {
        this.status = AppointmentStatus.COMPLETED;
        System.out.println("Appointment completed: " + appointmentId);
    }
    
    public boolean canBeRescheduled() {
        return status == AppointmentStatus.CONFIRMED && 
               appointmentDateTime.isAfter(LocalDateTime.now().plusHours(24));
    }
    
    @Override
    public String toString() {
        return String.format("Appointment[ID: %s, Patient: %s, Doctor: %s, Time: %s, Status: %s]",
                appointmentId, patient.getName(), doctor.getName(), appointmentDateTime, status);
    }
}