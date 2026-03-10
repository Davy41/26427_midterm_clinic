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

## Features Implemented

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
