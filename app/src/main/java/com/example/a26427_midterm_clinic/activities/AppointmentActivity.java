package com.example.a26427_midterm_clinic.activities;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.a26427_midterm_clinic.R;
import com.example.a26427_midterm_clinic.dao.DatabaseHelper;
import com.example.a26427_midterm_clinic.model.Appointment;
import com.example.a26427_midterm_clinic.model.Patient;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class AppointmentActivity extends AppCompatActivity {
    private Spinner spPatient;
    private EditText etDate, etReason;
    private DatabaseHelper db;
    private List<Patient> patients;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_appointment);

        db = new DatabaseHelper(this);
        spPatient = findViewById(R.id.spPatient);
        etDate = findViewById(R.id.etAppointmentDate);
        etReason = findViewById(R.id.etReason);

        patients = db.getAllPatients();
        List<String> patientNames = new ArrayList<>();
        patientNames.add("Select Patient");
        for (Patient p : patients) patientNames.add(p.getFullName());

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, patientNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spPatient.setAdapter(adapter);

        etDate.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(this, (view, year, month, day) -> 
                etDate.setText(year + "-" + (month + 1) + "-" + day), 
                cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
        });

        findViewById(R.id.btnSaveAppointment).setOnClickListener(v -> saveAppointment());
    }

    private void saveAppointment() {
        int patientPos = spPatient.getSelectedItemPosition();
        String date = etDate.getText().toString().trim();
        String reason = etReason.getText().toString().trim();

        if (patientPos == 0 || date.isEmpty() || reason.isEmpty()) {
            Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            Appointment appointment = new Appointment(0, patients.get(patientPos - 1).getId(), date, reason);
            long result = db.insertAppointment(appointment);
            Toast.makeText(this, result > 0 ? "Appointment saved successfully" : "Failed to save appointment", Toast.LENGTH_SHORT).show();
            if (result > 0) finish();
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
