package com.example.a26427_midterm_clinic.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import com.example.a26427_midterm_clinic.model.Appointment;
import com.example.a26427_midterm_clinic.model.Consultation;
import com.example.a26427_midterm_clinic.model.Patient;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "clinic.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE patients (id INTEGER PRIMARY KEY AUTOINCREMENT, fullName TEXT NOT NULL, phone TEXT NOT NULL, gender TEXT NOT NULL, birthDate TEXT NOT NULL)");
        db.execSQL("CREATE TABLE appointments (id INTEGER PRIMARY KEY AUTOINCREMENT, patientId INTEGER NOT NULL, date TEXT NOT NULL, reason TEXT NOT NULL, FOREIGN KEY(patientId) REFERENCES patients(id) ON DELETE CASCADE)");
        db.execSQL("CREATE TABLE consultations (id INTEGER PRIMARY KEY AUTOINCREMENT, appointmentId INTEGER NOT NULL, diagnosis TEXT NOT NULL, prescription TEXT NOT NULL, fee REAL NOT NULL, FOREIGN KEY(appointmentId) REFERENCES appointments(id) ON DELETE CASCADE)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS consultations");
        db.execSQL("DROP TABLE IF EXISTS appointments");
        db.execSQL("DROP TABLE IF EXISTS patients");
        onCreate(db);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    // Patient CRUD
    public long insertPatient(Patient patient) throws SQLiteException {
        try (SQLiteDatabase db = getWritableDatabase()) {
            ContentValues values = new ContentValues();
            values.put("fullName", patient.getFullName());
            values.put("phone", patient.getPhone());
            values.put("gender", patient.getGender());
            values.put("birthDate", patient.getBirthDate());
            return db.insertOrThrow("patients", null, values);
        }
    }

    public List<Patient> getAllPatients() {
        List<Patient> patients = new ArrayList<>();
        try (SQLiteDatabase db = getReadableDatabase(); Cursor cursor = db.rawQuery("SELECT * FROM patients", null)) {
            while (cursor.moveToNext()) {
                patients.add(new Patient(cursor.getInt(0), cursor.getString(1), cursor.getString(2), cursor.getString(3), cursor.getString(4)));
            }
        } catch (SQLiteException e) {
            e.printStackTrace();
        }
        return patients;
    }

    public int updatePatient(Patient patient) throws SQLiteException {
        try (SQLiteDatabase db = getWritableDatabase()) {
            ContentValues values = new ContentValues();
            values.put("fullName", patient.getFullName());
            values.put("phone", patient.getPhone());
            values.put("gender", patient.getGender());
            values.put("birthDate", patient.getBirthDate());
            return db.update("patients", values, "id=?", new String[]{String.valueOf(patient.getId())});
        }
    }

    public int deletePatient(int id) throws SQLiteException {
        try (SQLiteDatabase db = getWritableDatabase()) {
            return db.delete("patients", "id=?", new String[]{String.valueOf(id)});
        }
    }

    // Appointment CRUD
    public long insertAppointment(Appointment appointment) throws SQLiteException {
        try (SQLiteDatabase db = getWritableDatabase()) {
            ContentValues values = new ContentValues();
            values.put("patientId", appointment.getPatientId());
            values.put("date", appointment.getDate());
            values.put("reason", appointment.getReason());
            return db.insertOrThrow("appointments", null, values);
        }
    }

    public List<Appointment> getAllAppointments() {
        List<Appointment> appointments = new ArrayList<>();
        try (SQLiteDatabase db = getReadableDatabase(); Cursor cursor = db.rawQuery("SELECT * FROM appointments", null)) {
            while (cursor.moveToNext()) {
                appointments.add(new Appointment(cursor.getInt(0), cursor.getInt(1), cursor.getString(2), cursor.getString(3)));
            }
        } catch (SQLiteException e) {
            e.printStackTrace();
        }
        return appointments;
    }

    public int updateAppointment(Appointment appointment) throws SQLiteException {
        try (SQLiteDatabase db = getWritableDatabase()) {
            ContentValues values = new ContentValues();
            values.put("patientId", appointment.getPatientId());
            values.put("date", appointment.getDate());
            values.put("reason", appointment.getReason());
            return db.update("appointments", values, "id=?", new String[]{String.valueOf(appointment.getId())});
        }
    }

    public int deleteAppointment(int id) throws SQLiteException {
        try (SQLiteDatabase db = getWritableDatabase()) {
            return db.delete("appointments", "id=?", new String[]{String.valueOf(id)});
        }
    }

    // Consultation CRUD
    public long insertConsultation(Consultation consultation) throws SQLiteException {
        try (SQLiteDatabase db = getWritableDatabase()) {
            ContentValues values = new ContentValues();
            values.put("appointmentId", consultation.getAppointmentId());
            values.put("diagnosis", consultation.getDiagnosis());
            values.put("prescription", consultation.getPrescription());
            values.put("fee", consultation.getFee());
            return db.insertOrThrow("consultations", null, values);
        }
    }

    public List<Consultation> getAllConsultations() {
        List<Consultation> consultations = new ArrayList<>();
        try (SQLiteDatabase db = getReadableDatabase(); Cursor cursor = db.rawQuery("SELECT * FROM consultations", null)) {
            while (cursor.moveToNext()) {
                consultations.add(new Consultation(cursor.getInt(0), cursor.getInt(1), cursor.getString(2), cursor.getString(3), cursor.getDouble(4)));
            }
        } catch (SQLiteException e) {
            e.printStackTrace();
        }
        return consultations;
    }

    public int updateConsultation(Consultation consultation) throws SQLiteException {
        try (SQLiteDatabase db = getWritableDatabase()) {
            ContentValues values = new ContentValues();
            values.put("appointmentId", consultation.getAppointmentId());
            values.put("diagnosis", consultation.getDiagnosis());
            values.put("prescription", consultation.getPrescription());
            values.put("fee", consultation.getFee());
            return db.update("consultations", values, "id=?", new String[]{String.valueOf(consultation.getId())});
        }
    }

    public int deleteConsultation(int id) throws SQLiteException {
        try (SQLiteDatabase db = getWritableDatabase()) {
            return db.delete("consultations", "id=?", new String[]{String.valueOf(id)});
        }
    }

    // JOIN query: Get appointment count per patient
    public int getAppointmentCountForPatient(int patientId) {
        try (SQLiteDatabase db = getReadableDatabase(); Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM appointments WHERE patientId=?", new String[]{String.valueOf(patientId)})) {
            if (cursor.moveToFirst()) return cursor.getInt(0);
        } catch (SQLiteException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
