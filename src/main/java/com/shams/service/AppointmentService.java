package com.shams.service;

import com.shams.domain.model.Appointment;
import com.shams.domain.model.AppointmentStatus;
import com.shams.domain.model.Doctor;
import com.shams.domain.model.Patient;

import com.shams.domain.model.*;
import com.shams.repository.AppointmentRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final ReminderService reminderService;
    
    public AppointmentService(AppointmentRepository appointmentRepository, 
                            ReminderService reminderService) {
        this.appointmentRepository = appointmentRepository;
        this.reminderService = reminderService;
    }
    
    /**
     * Complex method: Books appointment with conflict checking and reminder scheduling
     */
    public Appointment bookAppointment(Patient patient, Doctor doctor, 
                                     LocalDateTime preferredTime, int duration, String reason) {
        
        System.out.println("\n=== Starting Appointment Booking Process ===");
        System.out.println("Patient: " + patient.getName());
        System.out.println("Doctor: " + doctor.getName());
        System.out.println("Preferred Time: " + preferredTime);
        
        // Step 1: Check for scheduling conflicts
        if (hasSchedulingConflict(doctor, patient, preferredTime, duration)) {
            System.out.println("❌ Scheduling conflict detected!");
            throw new RuntimeException("Cannot book appointment - scheduling conflict detected");
        }
        
        // Step 2: Create appointment
        Appointment appointment = new Appointment(patient, doctor, preferredTime, duration, reason);
        System.out.println("✅ Appointment created: " + appointment.getAppointmentId());
        
        // Step 3: Save appointment
        appointmentRepository.save(appointment);
        System.out.println("✅ Appointment saved to repository");
        
        // Step 4: Schedule automated reminders
        reminderService.scheduleReminders(appointment);
        System.out.println("✅ Reminders scheduled for appointment");
        
        System.out.println("=== Appointment Booking Completed Successfully ===\n");
        
        return appointment;
    }
    
    /**
     * Complex method: Reschedules appointment with conflict checking
     */
    public boolean rescheduleAppointment(String appointmentId, LocalDateTime newDateTime) {
        System.out.println("\n=== Starting Appointment Rescheduling ===");
        
        Appointment appointment = appointmentRepository.findById(appointmentId);
        if (appointment == null) {
            System.out.println("❌ Appointment not found: " + appointmentId);
            return false;
        }
        
        if (!appointment.canBeRescheduled()) {
            System.out.println("❌ Appointment cannot be rescheduled");
            return false;
        }
        
        // Check for conflicts with new time
        if (hasSchedulingConflict(appointment.getDoctor(), appointment.getPatient(), 
                                newDateTime, appointment.getDurationMinutes())) {
            System.out.println("❌ Conflict detected at new time: " + newDateTime);
            return false;
        }
        
        // Reschedule the appointment
        appointment.reschedule(newDateTime);
        appointmentRepository.update(appointment);
        
        // Reschedule reminders
        reminderService.rescheduleReminders(appointment);
        
        System.out.println("✅ Appointment rescheduled successfully to: " + newDateTime);
        return true;
    }
    
    /**
     * Complex logic: Checks for double-booking conflicts
     */
    private boolean hasSchedulingConflict(Doctor doctor, Patient patient, 
                                        LocalDateTime time, int duration) {
        List<Appointment> doctorAppointments = appointmentRepository.findByDoctor(doctor);
        List<Appointment> patientAppointments = appointmentRepository.findByPatient(patient);
        
        // Check doctor conflicts
        boolean doctorConflict = doctorAppointments.stream()
            .anyMatch(apt -> isTimeOverlap(apt, time, duration) && 
                            apt.getStatus() != AppointmentStatus.CANCELLED);
        
        // Check patient conflicts  
        boolean patientConflict = patientAppointments.stream()
            .anyMatch(apt -> isTimeOverlap(apt, time, duration) && 
                            apt.getStatus() != AppointmentStatus.CANCELLED);
        
        if (doctorConflict) {
            System.out.println("⚠️  Doctor has conflicting appointment at: " + time);
        }
        if (patientConflict) {
            System.out.println("⚠️  Patient has conflicting appointment at: " + time);
        }
        
        return doctorConflict || patientConflict;
    }
    
    private boolean isTimeOverlap(Appointment existing, LocalDateTime newTime, int newDuration) {
        LocalDateTime existingStart = existing.getAppointmentDateTime();
        LocalDateTime existingEnd = existingStart.plusMinutes(existing.getDurationMinutes());
        LocalDateTime newEnd = newTime.plusMinutes(newDuration);
        
        return newTime.isBefore(existingEnd) && newEnd.isAfter(existingStart);
    }
    
    public List<Appointment> getDoctorAppointments(Doctor doctor) {
        return appointmentRepository.findByDoctor(doctor);
    }
    
    public List<Appointment> getPatientAppointments(Patient patient) {
        return appointmentRepository.findByPatient(patient);
    }
}