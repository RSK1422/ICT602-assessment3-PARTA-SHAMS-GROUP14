package com.shams.service;

import com.shams.domain.model.*;
import com.shams.repository.AppointmentRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;
import java.util.List;

public class IntegrationTest {

    @Test
    void testServiceRepositoryIntegration() {
        System.out.println("Testing: Service-Repository Integration");
        
        AppointmentRepository repository = new AppointmentRepository();
        ReminderService reminderService = new ReminderService();
        AppointmentService service = new AppointmentService(repository, reminderService);
        
        Patient patient = new Patient("INT001", "Integration Patient", "integration@test.com", 
                                    "0412000003", "1995-05-15", "Integration Insurance");
        Doctor doctor = new Doctor("INT001", "Dr. Integration", "integration@clinic.com", 
                                 "0412000004", "Integration Specialty", "MD");
        
        LocalDateTime appointmentTime = LocalDateTime.now().plusDays(1).withHour(14);
        Appointment createdAppointment = service.bookAppointment(
            patient, doctor, appointmentTime, 30, "Integration test");
        
        // Verify repository persistence
        Appointment retrievedAppointment = repository.findById(createdAppointment.getAppointmentId());
        
        assertNotNull(retrievedAppointment);
        assertEquals(createdAppointment.getAppointmentId(), retrievedAppointment.getAppointmentId());
        assertEquals(createdAppointment.getPatient(), retrievedAppointment.getPatient());
        assertEquals(createdAppointment.getDoctor(), retrievedAppointment.getDoctor());
        
        System.out.println("✅ PASS: Integration test successful");
        System.out.println("   - Created: " + createdAppointment.getAppointmentId());
        System.out.println("   - Retrieved: " + retrievedAppointment.getAppointmentId());
    }

    @Test
    void testCompleteWorkflow() {
        System.out.println("Testing: Complete Workflow");
        
        AppointmentRepository repository = new AppointmentRepository();
        ReminderService reminderService = new ReminderService();
        AppointmentService service = new AppointmentService(repository, reminderService);
        
        // Create multiple patients and appointments
        Patient patient1 = new Patient("WORK001", "Workflow Patient 1", "workflow1@test.com", 
                                     "0412000005", "1990-01-01", "Workflow Ins 1");
        Patient patient2 = new Patient("WORK002", "Workflow Patient 2", "workflow2@test.com", 
                                     "0412000006", "1991-02-02", "Workflow Ins 2");
        Doctor doctor = new Doctor("WORK001", "Dr. Workflow", "workflow@clinic.com", 
                                 "0412000007", "Workflow Specialty", "MD");
        
        // Step 1: Book first appointment
        LocalDateTime time1 = LocalDateTime.now().plusDays(1).withHour(9);
        Appointment appt1 = service.bookAppointment(patient1, doctor, time1, 30, "Morning appointment");
        assertNotNull(appt1);
        
        // Step 2: Try to book conflict (should fail)
        assertThrows(RuntimeException.class, 
            () -> service.bookAppointment(patient2, doctor, time1, 30, "Conflict appointment"));
        
        // Step 3: Book different time (should succeed)
        LocalDateTime time2 = LocalDateTime.now().plusDays(1).withHour(10);
        Appointment appt2 = service.bookAppointment(patient2, doctor, time2, 30, "Late morning");
        assertNotNull(appt2);
        
        // Step 4: Verify all appointments in repository
        List<Appointment> allAppointments = repository.findAll();
        assertEquals(2, allAppointments.size());
        
        System.out.println("✅ PASS: Complete workflow successful");
        System.out.println("   - Total appointments: " + allAppointments.size());
        System.out.println("   - Conflict prevention: Working");
        System.out.println("   - Data persistence: Verified");
    }
}