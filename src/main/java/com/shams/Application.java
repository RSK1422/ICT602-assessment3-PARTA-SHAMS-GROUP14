package com.shams;

import com.shams.domain.model.Patient;
import com.shams.domain.model.Doctor;
import com.shams.domain.model.Appointment;
import com.shams.service.AppointmentService;
import com.shams.service.ReminderService;
import com.shams.repository.AppointmentRepository;

import com.shams.domain.model.*;

import java.time.LocalDateTime;

public class Application {
    public static void main(String[] args) {
        System.out.println("🏥 SHAMS Healthcare System Starting...\n");
        
        // Initialize services
        AppointmentRepository repository = new AppointmentRepository();
        ReminderService reminderService = new ReminderService();
        AppointmentService appointmentService = new AppointmentService(repository, reminderService);
        
        // Create sample data
        Patient patient1 = new Patient("PAT001", "John Doe", "john@email.com", "0412345678", "1990-01-01", "Medicare");
        Patient patient2 = new Patient("PAT002", "Jane Smith", "jane@email.com", "0412345679", "1985-05-15", "Bupa");
        
        Doctor doctor1 = new Doctor("DOC001", "Dr. Smith", "smith@clinic.com", "0412000001", "Cardiology", "MBBS, MD");
        Doctor doctor2 = new Doctor("DOC002", "Dr. Johnson", "johnson@clinic.com", "0412000002", "Pediatrics", "MBBS, DCH");
        
        // DEMO: Test the complex appointment booking module
        System.out.println("=== DEMONSTRATING COMPLEX APPOINTMENT MODULE ===\n");
        
        try {
            // Test 1: Successful booking
            System.out.println("📋 TEST 1: Successful Appointment Booking");
            LocalDateTime appointmentTime = LocalDateTime.now().plusDays(1).withHour(10).withMinute(0);
            Appointment appointment1 = appointmentService.bookAppointment(
                patient1, doctor1, appointmentTime, 30, "Regular checkup");
            System.out.println("✅ Created: " + appointment1 + "\n");
            
            // Test 2: Conflict detection  
            System.out.println("📋 TEST 2: Conflict Detection");
            try {
                Appointment appointment2 = appointmentService.bookAppointment(
                    patient2, doctor1, appointmentTime, 30, "Urgent consultation");
            } catch (Exception e) {
                System.out.println("✅ Correctly prevented double-booking: " + e.getMessage() + "\n");
            }
            
            // Test 3: Successful different time booking
            System.out.println("📋 TEST 3: Booking at Different Time");
            LocalDateTime differentTime = LocalDateTime.now().plusDays(1).withHour(11).withMinute(0);
            Appointment appointment3 = appointmentService.bookAppointment(
                patient2, doctor1, differentTime, 30, "Follow-up");
            System.out.println("✅ Created: " + appointment3 + "\n");
            
            // Test 4: Rescheduling
            System.out.println("📋 TEST 4: Appointment Rescheduling");
            LocalDateTime newTime = LocalDateTime.now().plusDays(2).withHour(14).withMinute(0);
            boolean rescheduled = appointmentService.rescheduleAppointment(appointment1.getAppointmentId(), newTime);
            System.out.println("✅ Reschedule " + (rescheduled ? "successful" : "failed") + "\n");
            
            // Display all appointments
            System.out.println("📋 FINAL APPOINTMENTS:");
            appointmentService.getDoctorAppointments(doctor1).forEach(System.out::println);
            
        } catch (Exception e) {
            System.err.println("Error during demo: " + e.getMessage());
            e.printStackTrace();
        }
        
        // Wait for reminders to demonstrate (in demo mode they come quickly)
        System.out.println("\n⏳ Waiting for reminders to trigger...");
        try {
            Thread.sleep(15000); // Wait 15 seconds to see reminders
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        reminderService.shutdown();
        System.out.println("\n🎯 Demo completed successfully!");
    }
}