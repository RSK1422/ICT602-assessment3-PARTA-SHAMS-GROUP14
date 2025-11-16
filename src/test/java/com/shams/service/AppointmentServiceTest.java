package com.shams.service;

import com.shams.domain.model.*;
import com.shams.repository.AppointmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class AppointmentServiceTest {
    private AppointmentService appointmentService;
    private AppointmentRepository repository;
    private ReminderService reminderService;
    private Patient patient;
    private Doctor doctor;
    
    @BeforeEach
    void setUp() {
        repository = new AppointmentRepository();
        reminderService = new ReminderService();
        appointmentService = new AppointmentService(repository, reminderService);
        
        patient = new Patient("PAT001", "Test Patient", "test@email.com", "0412345678", "2000-01-01", "Test Insurance");
        doctor = new Doctor("DOC001", "Test Doctor", "doctor@test.com", "0412000000", "General", "MBBS");
    }
    
    @Test
    void testSuccessfulAppointmentBooking() {
        LocalDateTime appointmentTime = LocalDateTime.now().plusDays(1);
        
        Appointment appointment = appointmentService.bookAppointment(
            patient, doctor, appointmentTime, 30, "Test appointment");
        
        assertNotNull(appointment);
        assertEquals(patient, appointment.getPatient());
        assertEquals(doctor, appointment.getDoctor());
        assertEquals(appointmentTime, appointment.getAppointmentDateTime());
    }
    
    @Test
    void testConflictDetection() {
        LocalDateTime appointmentTime = LocalDateTime.now().plusDays(1);
        
        // Book first appointment
        appointmentService.bookAppointment(patient, doctor, appointmentTime, 30, "First appointment");
        
        // Try to book conflicting appointment
        Patient anotherPatient = new Patient("PAT002", "Another Patient", "another@email.com", "0412345679", "2000-01-02", "Other Insurance");
        
        Exception exception = assertThrows(RuntimeException.class, () -> {
            appointmentService.bookAppointment(anotherPatient, doctor, appointmentTime, 30, "Conflicting appointment");
        });
        
        assertTrue(exception.getMessage().contains("scheduling conflict"));
    }
    
    @Test
    void testRescheduleAppointment() {
        LocalDateTime originalTime = LocalDateTime.now().plusDays(1);
        LocalDateTime newTime = LocalDateTime.now().plusDays(2);
        
        Appointment appointment = appointmentService.bookAppointment(
            patient, doctor, originalTime, 30, "Appointment to reschedule");
        
        boolean result = appointmentService.rescheduleAppointment(appointment.getAppointmentId(), newTime);
        
        assertTrue(result);
    }
}