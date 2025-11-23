# SHAMS Healthcare System - README

## System Requirements
- **Operating System**: Windows, macOS, or Linux
- **Java Version**: 17 or higher
- **Build Tool**: Java Compiler (javac) - No additional dependencies required

## Quick Start Instructions

### Step 1: Verify Java Installation
Open command prompt/terminal and run:
java -version

Expected output: `java version "17.x.x"` or higher

### Step 2: Navigate to Project Directory
cd shams-healthcare/src/main/java


### Step 3: Compile the Application
javac com/shams/domain/model/.java com/shams/repository/.java com/shams/service/*.java com/shams/Application.java

### Step 4: Run the Application
java com.shams.Application


## Sample Data Included
The system automatically loads with the following test data:

**Patients:**
- John Doe (ID: PAT001) - Email: john@email.com
- Jane Smith (ID: PAT002) - Email: jane@email.com

**Doctors:**
- Dr. Smith (ID: DOC001) - Cardiology Specialist
- Dr. Johnson (ID: DOC002) - Pediatrics Specialist

## Steps for Markers to Follow

### Test 1: Basic Functionality Verification
1. Run the application using Step 4 above
2. Observe the automated test sequence
3. Verify that appointment booking works without errors

### Test 2: Conflict Detection Testing
1. The system will automatically demonstrate conflict detection
2. Watch for "Scheduling conflict detected" message
3. Confirm system prevents double-booking

### Test 3: Automated Reminder System
1. Wait 15 seconds during execution
2. Observe email and SMS reminder outputs in console
3. Verify reminders are scheduled for both appointments

## Expected Output Sequence
1. System startup message
2. Test 1: Successful appointment booking
3. Test 2: Conflict detection and prevention
4. Test 3: Alternative time booking
5. Final appointments display
6. Automated reminders (after delay)

## Developer Guide

### Core Class Implementation Locations

**Domain Layer Classes** (`com/shams/domain/model/`):
- `User.java` - Base class for all system users
- `Patient.java` - Extends User, represents patients
- `Doctor.java` - Extends User, represents healthcare providers
- `Appointment.java` - Core appointment entity with business logic
- `AppointmentStatus.java` - Enum defining appointment states

**Service Layer Classes** (`com/shams/service/`):
- `AppointmentService.java` - **MAIN COMPLEX MODULE**
  - `bookAppointment()` method with conflict detection
  - Conflict resolution logic
  - Scheduling conflict detection algorithm
- `ReminderService.java` - Automated notification system
  - Reminder scheduling
  - Multi-channel reminder delivery

**Repository Layer** (`com/shams/repository/`):
- `AppointmentRepository.java` - Data persistence layer
  - In-memory storage implementation
  - CRUD operations for appointments

**Main Application** (`com/shams/Application.java`):
- Service initialization
- Sample data creation
- Automated test sequence
- Demonstrates all complex module features

### Key Method Locations

**Conflict Detection Logic:**
- File: `AppointmentService.java`
- Method: `hasSchedulingConflict()`
- Method: `isTimeOverlap()`

**Appointment Business Logic:**
- File: `Appointment.java`
- Method: `canBeRescheduled()`
- Method: `reschedule()`

**Reminder System:**
- File: `ReminderService.java`
- Method: `scheduleReminders()`
- Method: `scheduleEmailReminder()`
- Method: `scheduleSMSReminder()`

## Troubleshooting Guide

**Common Issues:**

1. **Compilation Errors:**
   - Ensure all files are in correct package structure
   - Verify Java 17+ is installed
   - Check file paths match package declarations

2. **Runtime Errors:**
   - Run from `src/main/java` directory
   - Verify all .class files are generated
   - Check console for specific error messages

**Verification Commands:**
dir com/shams/domain/model/
dir com/shams/service/
dir com/shams/repository/
javac -version
java -version


---
Project: SHAMS Healthcare System  
Team: Melbourne 14  
Course: ICT602 Software Engineering  
Assignment: 3 - Part A