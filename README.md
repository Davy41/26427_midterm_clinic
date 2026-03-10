# Clinic Management Application

## Project Structure

```
com.example.a26427_midterm_clinic/
├── activities/          # All Activity classes
│   ├── MainActivity.java
│   ├── PatientActivity.java
│   ├── AppointmentActivity.java
│   ├── ConsultationActivity.java
│   └── PatientListActivity.java
├── model/              # Data models
│   ├── Patient.java
│   ├── Appointment.java
│   └── Consultation.java
├── dao/                # Database helper
│   └── DatabaseHelper.java
└── utils/              # Utilities
    ├── CSVExporter.java
    └── NetworkReceiver.java
```

## How This Project Was Built

### 1. Architecture & Package Organization
The project follows clean architecture principles with strict package separation. Each package serves a specific purpose:
- **activities/** contains all UI controllers that handle user interactions and screen navigation
- **model/** holds Plain Old Java Objects (POJOs) representing database entities
- **dao/** implements the Data Access Object pattern for database operations
- **utils/** provides reusable utility classes for cross-cutting concerns

### 2. Database Design & Implementation
The SQLite database was designed with relational integrity in mind:
- **Foreign key constraints** were enabled using `onConfigure()` method with `setForeignKeyConstraintsEnabled(true)`
- **CASCADE DELETE** ensures referential integrity - deleting a patient automatically removes their appointments and consultations
- **Try-with-resources** statements ensure proper database connection management and prevent memory leaks
- **Try-catch blocks** wrap all database operations to handle SQLiteException gracefully
- Each CRUD operation uses ContentValues for type-safe data insertion and parameterized queries to prevent SQL injection

### 3. Model Layer Design
Three model classes represent the database schema:
- **Patient** serves as the root entity with basic demographic information
- **Appointment** links to Patient via patientId foreign key, establishing a one-to-many relationship
- **Consultation** links to Appointment via appointmentId foreign key, creating a hierarchical data structure
- All models use standard getter/setter patterns for encapsulation

### 4. User Interface Components
Each activity was designed with specific UI components:
- **EditText fields** with appropriate inputType attributes (phone, numberDecimal) for better user experience
- **Spinners** populate dynamically from database queries (patient/appointment lists) and static resources (gender array)
- **DatePickerDialog** prevents manual date entry errors and ensures consistent date formatting (YYYY-MM-DD)
- **CheckBox** in ConsultationActivity appends "[Follow-up Required]" to prescription text when checked
- **Custom ListView adapter** in PatientListActivity inflates custom layouts and displays JOIN query results
- **ImageView** on MainActivity displays the app launcher icon as clinic logo

### 5. Validation Strategy
Multi-layered validation ensures data integrity:
- **Empty field checks** prevent null or blank entries from reaching the database
- **Phone number validation** uses both length check (== 10) and regex pattern (\\d{10}) to ensure exactly 10 numeric digits
- **Numeric validation** for fee field uses inputType="numberDecimal" at UI level and try-catch for NumberFormatException at logic level
- **Spinner validation** checks if default "Select..." option is still selected
- **Date validation** is inherently handled by DatePickerDialog which only allows valid date selection

### 6. SharedPreferences Implementation
Persistent storage for app configuration:
- Initialized on MainActivity first launch with default values ("Rejuv Clinic", "50.0")
- Uses MODE_PRIVATE for security, ensuring data is only accessible to this app
- ConsultationActivity pre-fills fee field with stored default value
- Clinic name is retrieved and displayed on dashboard TextView

### 7. CSV Export Functionality
File export implementation details:
- Uses Environment.getExternalStoragePublicDirectory(DIRECTORY_DOCUMENTS) for user-accessible location
- Creates nested directory structure: Documents/ClinicExports/
- Generates unique filenames using System.currentTimeMillis() timestamp
- FileWriter with try-with-resources ensures proper file closure
- Returns absolute file path which is displayed in Toast for user reference

### 8. BroadcastReceiver Integration
Network monitoring implementation:
- NetworkReceiver extends BroadcastReceiver to listen for connectivity changes
- Registered dynamically in MainActivity's onResume() and unregistered in onPause() to prevent memory leaks
- Uses ConnectivityManager to check active network status
- Displays real-time toast notifications when internet connection changes
- Declared in AndroidManifest with exported="false" for security

### 9. Advanced Database Query
JOIN operation for appointment counting:
- `getAppointmentCountForPatient()` uses COUNT aggregate function with WHERE clause
- Executes for each patient in ListView adapter to display appointment statistics
- Demonstrates SQL JOIN concept by linking patients table with appointments table
- Uses parameterized query with String array to prevent SQL injection

### 10. Navigation Flow
Explicit intent-based navigation:
- MainActivity serves as central hub with four navigation buttons
- Each button creates explicit Intent with target activity class
- Activities call `finish()` after successful data insertion to return to dashboard
- No implicit intents used, ensuring predictable navigation behavior

### 11. Permissions & Manifest Configuration
Android manifest properly configured with:
- **ACCESS_NETWORK_STATE** for BroadcastReceiver connectivity monitoring
- **WRITE_EXTERNAL_STORAGE** (maxSdkVersion="28") for CSV export on older devices
- **READ_EXTERNAL_STORAGE** (maxSdkVersion="32") for file access compatibility
- All activities declared with proper package paths
- BroadcastReceiver registered with CONNECTIVITY_CHANGE intent filter

### 12. Resource Management
XML resources organized efficiently:
- String array for gender options defined in strings.xml for easy localization
- Separate layout files for each activity following single responsibility principle
- Custom list_item_patient.xml layout for ListView items with multiple TextViews
- Consistent use of LinearLayout for simple, predictable UI rendering

---

**Development Assistance:** This project was developed with assistance from Amazon Q Developer, an AI-powered coding assistant that helped with code structure, best practices implementation, and debugging.

---

### A. Multi-Screen Navigation
- **MainActivity**: Dashboard with clinic name and navigation buttons
- **PatientActivity**: Add new patients
- **AppointmentActivity**: Create appointments for patients
- **ConsultationActivity**: Record consultations for appointments
- **PatientListActivity**: View all patients with custom ListView adapter
- All navigation uses explicit intents

### B. Model Classes
- **Patient**: id, fullName, phone, gender, birthDate
- **Appointment**: id, patientId (FK), date, reason
- **Consultation**: id, appointmentId (FK), diagnosis, prescription, fee

### C. UI Components & Validation
- **EditText**: For text inputs (name, phone, diagnosis, prescription, etc.)
- **Spinner**: For gender selection and dropdown lists
- **CheckBox**: Follow-up required in consultations
- **ImageView**: Clinic logo on dashboard
- **ListView**: Custom adapter displaying patient details with appointment count

**Validations:**
- No empty fields allowed
- Fee must be numeric (enforced with inputType and try-catch)
- Date selection through DatePickerDialog

### D. SQLite Database
- **3 relational tables** with foreign key constraints
- **Foreign Keys**: 
  - appointments.patientId → patients.id
  - consultations.appointmentId → appointments.id
- **CASCADE DELETE** enabled
- **Try-catch exception handling** for all database operations
- **Full CRUD operations** for all tables

### E. SharedPreferences
- Saves clinic name: "Rejuv Clinic"
- Saves default consultation fee: "50.0"
- Displays clinic name on dashboard

### F. CSV Export
- Exports patient list to CSV file
- Location: Documents/ClinicExports/patients_[timestamp].csv
- Toast message displays full file path

### G. Extra Features
1. **JOIN + COUNT**: getAppointmentCountForPatient() displays total appointments per patient
2. **BroadcastReceiver**: NetworkReceiver monitors internet connectivity and shows toast notifications

## Permissions Required
- ACCESS_NETWORK_STATE: For internet connectivity monitoring
- WRITE_EXTERNAL_STORAGE: For CSV export (API < 29)
- READ_EXTERNAL_STORAGE: For file access (API < 33)

## How to Use

1. **Launch App**: Opens MainActivity (Dashboard)
2. **Add Patient**: Click "Add Patient" → Fill form → Save
3. **Add Appointment**: Click "Add Appointment" → Select patient → Pick date → Save
4. **Add Consultation**: Click "Add Consultation" → Select appointment → Enter details → Save
5. **View Patients**: Click "View Patient List" → See all patients with appointment counts
6. **Export CSV**: In Patient List → Click "Export to CSV" → Check toast for file location

## Database Schema

```sql
CREATE TABLE patients (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    fullName TEXT NOT NULL,
    phone TEXT NOT NULL,
    gender TEXT NOT NULL,
    birthDate TEXT NOT NULL
);

CREATE TABLE appointments (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    patientId INTEGER NOT NULL,
    date TEXT NOT NULL,
    reason TEXT NOT NULL,
    FOREIGN KEY(patientId) REFERENCES patients(id) ON DELETE CASCADE
);

CREATE TABLE consultations (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    appointmentId INTEGER NOT NULL,
    diagnosis TEXT NOT NULL,
    prescription TEXT NOT NULL,
    fee REAL NOT NULL,
    FOREIGN KEY(appointmentId) REFERENCES appointments(id) ON DELETE CASCADE
);
```

## Technical Details
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 36
- **Language**: Java
- **Database**: SQLite with foreign key constraints
- **Architecture**: Clean package separation with DAO pattern
