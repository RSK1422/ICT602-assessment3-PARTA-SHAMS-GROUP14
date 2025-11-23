package com.shams.service;

import com.shams.domain.model.*;
import com.shams.repository.AppointmentRepository;
import java.time.LocalDateTime;

public class PerformanceTest {
    
    public void testBookingPerformance() {
        System.out.println("\n⚡ Performance Test: Booking Operations");
        
        AppointmentRepository repository = new AppointmentRepository();
        ReminderService reminderService = new ReminderService();
        AppointmentService appointmentService = new AppointmentService(repository, reminderService);
        
        Patient patient = new Patient("PERF001", "Performance Patient", 
                                    "perf@test.com", "0412000001", 
                                    "1990-01-01", "Perf Insurance");
        Doctor doctor = new Doctor("PERF001", "Dr. Performance", "perf@clinic.com", 
                                 "0412000002", "Performance Specialty", "MD");
        
        int iterations = 10;
        long totalTime = 0;
        
        for (int i = 0; i < iterations; i++) {
            LocalDateTime appointmentTime = LocalDateTime.now().plusDays(1).plusHours(i);
            
            long startTime = System.currentTimeMillis();
            
            try {
                Appointment appointment = appointmentService.bookAppointment(
                    patient, doctor, appointmentTime, 30, "Performance test " + i);
                
                long endTime = System.currentTimeMillis();
                long duration = endTime - startTime;
                totalTime += duration;
                
                System.out.println("   - Booking " + (i+1) + ": " + duration + "ms");
                
            } catch (Exception e) {
                System.out.println("   - Booking " + (i+1) + ": FAILED - " + e.getMessage());
            }
        }
        
        long averageTime = totalTime / iterations;
        System.out.println("📊 Average booking time: " + averageTime + "ms");
        
        if (averageTime < 200) {
            System.out.println("✅ PASS: Performance within acceptable limits");
        } else {
            System.out.println("⚠️  WARNING: Performance may be slow");
        }
    }
    
    public void testConflictDetectionPerformance() {
        System.out.println("\n⚡ Performance Test: Conflict Detection");
        
        AppointmentRepository repository = new AppointmentRepository();
        ReminderService reminderService = new ReminderService();
        AppointmentService appointmentService = new AppointmentService(repository, reminderService);
        
        Patient patient = new Patient("CONF001", "Conflict Patient", 
                                    "conflict@test.com", "0412000001", 
                                    "1990-01-01", "Conflict Insurance");
        Doctor doctor = new Doctor("CONF001", "Dr. Conflict", "conflict@clinic.com", 
                                 "0412000002", "Conflict Specialty", "MD");
        
        // Create multiple existing appointments
        for (int i = 0; i < 5; i++) {
            LocalDateTime existingTime = LocalDateTime.now().plusDays(1).plusHours(i);
            appointmentService.bookAppointment(patient, doctor, existingTime, 30, "Existing " + i);
        }
        
        int conflictChecks = 10;
        long totalTime = 0;
        
        for (int i = 0; i < conflictChecks; i++) {
            LocalDateTime testTime = LocalDateTime.now().plusDays(1).plusHours(i);
            
            long startTime = System.currentTimeMillis();
            
            try {
                // This will trigger conflict detection
                appointmentService.bookAppointment(patient, doctor, testTime, 30, "Conflict test " + i);
            } catch (RuntimeException e) {
                // Expected - this is a conflict
            }
            
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;
            totalTime += duration;
            
            System.out.println("   - Conflict check " + (i+1) + ": " + duration + "ms");
        }
        
        long averageTime = totalTime / conflictChecks;
        System.out.println("📊 Average conflict detection time: " + averageTime + "ms");
        
        if (averageTime < 100) {
            System.out.println("✅ PASS: Conflict detection performance excellent");
        } else if (averageTime < 200) {
            System.out.println("✅ PASS: Conflict detection performance acceptable");
        } else {
            System.out.println("⚠️  WARNING: Conflict detection may be slow");
        }
    }
    
    public void runAllPerformanceTests() {
        System.out.println("🚀 Running Performance Tests...");
        System.out.println("===========================================");
        
        testBookingPerformance();
        testConflictDetectionPerformance();
        
        System.out.println("===========================================");
        System.out.println("🎯 Performance tests completed!");
    }
    
    public static void main(String[] args) {
        PerformanceTest performanceTest = new PerformanceTest();
        performanceTest.runAllPerformanceTests();
    }
}