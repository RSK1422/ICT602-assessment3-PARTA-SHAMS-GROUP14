package com.shams.service;

import com.shams.domain.model.Appointment;
import java.time.LocalDateTime;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ReminderService {
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(5);
    
    public void scheduleReminders(Appointment appointment) {
        System.out.println("Scheduling reminders for appointment: " + appointment.getAppointmentId());
        
        // Schedule 24-hour email reminder (simulated with 5 seconds for demo)
        scheduleEmailReminder(appointment, 5);
        
        // Schedule 1-hour SMS reminder (simulated with 10 seconds for demo)  
        scheduleSMSReminder(appointment, 10);
    }
    
    public void rescheduleReminders(Appointment appointment) {
        System.out.println("Rescheduling reminders for: " + appointment.getAppointmentId());
        scheduleReminders(appointment);
    }
    
    private void scheduleEmailReminder(Appointment appointment, int delaySeconds) {
        scheduler.schedule(() -> {
            System.out.println("📧 EMAIL REMINDER: Appointment with Dr. " + 
                appointment.getDoctor().getName() + " at " + appointment.getAppointmentDateTime());
        }, delaySeconds, TimeUnit.SECONDS);
    }
    
    private void scheduleSMSReminder(Appointment appointment, int delaySeconds) {
        scheduler.schedule(() -> {
            System.out.println("📱 SMS REMINDER: Your appointment is in 1 hour - " + 
                appointment.getAppointmentDateTime());
        }, delaySeconds, TimeUnit.SECONDS);
    }
    
    public void shutdown() {
        scheduler.shutdown();
    }
}