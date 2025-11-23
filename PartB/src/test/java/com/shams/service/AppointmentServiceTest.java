package com.shams.service;

import com.shams.domain.model.*;
import com.shams.repository.AppointmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;

public class AppointmentServiceTest {
    private AppointmentService appointmentService;
    private AppointmentRepository appointmentRepository;
    private ReminderService reminderService;
    private Patient patient;
    private Doctor doctor;

    @BeforeEach
    void setUp() {
        appointmentRepository = new AppointmentRepository();
        reminderService = new ReminderService();
        appointmentService = new AppointmentService(appointmentRepository, reminderService);
        
        patient = new Patient("PAT001", "Test Patient", "test@email.com", 
                            "0412345678", "2000-01-01", "Test Insurance");
        doctor = new Doctor("DOC001", "Test Doctor", "doctor@test.com", 
                          "0412000000", "General Medicine", "MBBS");
    }

    @Test
    void testCreateAppointmentWithValidData() {
        System.out.println("Testing: Basic Appointment Creation");
        
        LocalDateTime appointmentTime = LocalDateTime.now().plusDays(1);
        
        Appointment appointment = appointmentService.bookAppointment(
            patient, doctor, appointmentTime, 30, "Test consultation");
        
        assertNotNull(appointment, "Appointment should not be null");
        assertEquals(patient, appointment.getPatient(), "Patient should match");
        assertEquals(doctor, appointment.getDoctor(), "Doctor should match");
        assertEquals(AppointmentStatus.CONFIRMED, appointment.getStatus());
        assertNotNull(appointment.getAppointmentId());
        
        System.out.println("✅ PASS: Appointment created - " + appointment.getAppointmentId());
    }

    @Test
    void testPreventDoubleBooking() {
        System.out.println("Testing: Double Booking Prevention");
        
        LocalDateTime appointmentTime = LocalDateTime.now().plusDays(1);
        
        // First booking should succeed
        appointmentService.bookAppointment(patient, doctor, appointmentTime, 30, "First appointment");
        
        Patient anotherPatient = new Patient("PAT002", "Another Patient", 
                                           "another@email.com", "0412345679", 
                                           "2000-01-02", "Other Insurance");
        
        // Second booking should fail
        Exception exception = assertThrows(RuntimeException.class, 
            () -> appointmentService.bookAppointment(anotherPatient, doctor, 
                                                   appointmentTime, 30, "Second appointment"));
        
        assertTrue(exception.getMessage().contains("scheduling conflict"));
        System.out.println("✅ PASS: Conflict detected - " + exception.getMessage());
    }

    @Test
    void testMultipleAppointmentsDifferentTimes() {
        System.out.println("Testing: Multiple Appointments at Different Times");
        
        Patient patient1 = new Patient("PAT003", "Patient One", "one@test.com", 
                                     "0412000001", "1990-01-01", "Ins One");
        Patient patient2 = new Patient("PAT004", "Patient Two", "two@test.com", 
                                     "0412000002", "1991-02-02", "Ins Two");
        
        LocalDateTime time1 = LocalDateTime.now().plusDays(1).withHour(10);
        LocalDateTime time2 = LocalDateTime.now().plusDays(1).withHour(11);
        
        Appointment appt1 = appointmentService.bookAppointment(patient1, doctor, time1, 30, "First");
        Appointment appt2 = appointmentService.bookAppointment(patient2, doctor, time2, 30, "Second");
        
        assertNotNull(appt1);
        assertNotNull(appt2);
        
        System.out.println("✅ PASS: Multiple appointments created successfully");
        System.out.println("   - Appointment 1: " + appt1.getAppointmentId());
        System.out.println("   - Appointment 2: " + appt2.getAppointmentId());
    }
}