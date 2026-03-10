package com.example.a26427_midterm_clinic.activities;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.a26427_midterm_clinic.R;
import com.example.a26427_midterm_clinic.dao.DatabaseHelper;
import com.example.a26427_midterm_clinic.model.Patient;
import java.util.Calendar;

public class PatientActivity extends AppCompatActivity {
    private EditText etFullName, etPhone, etBirthDate;
    private Spinner spGender;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient);

        db = new DatabaseHelper(this);
        etFullName = findViewById(R.id.etFullName);
        etPhone = findViewById(R.id.etPhone);
        etBirthDate = findViewById(R.id.etBirthDate);
        spGender = findViewById(R.id.spGender);

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.gender_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spGender.setAdapter(adapter);

        etBirthDate.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(this, (view, year, month, day) -> 
                etBirthDate.setText(year + "-" + (month + 1) + "-" + day), 
                cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
        });

        findViewById(R.id.btnSavePatient).setOnClickListener(v -> savePatient());
    }

    private void savePatient() {
        String name = etFullName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String birthDate = etBirthDate.getText().toString().trim();
        String gender = spGender.getSelectedItem().toString();

        if (name.isEmpty() || phone.isEmpty() || birthDate.isEmpty() || gender.equals("Select Gender")) {
            Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            return;
        }

        if (phone.length() != 10 || !phone.matches("\\d{10}")) {
            Toast.makeText(this, "Phone number must be exactly 10 digits", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            Patient patient = new Patient(0, name, phone, gender, birthDate);
            long result = db.insertPatient(patient);
            Toast.makeText(this, result > 0 ? "Patient saved successfully" : "Failed to save patient", Toast.LENGTH_SHORT).show();
            if (result > 0) finish();
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
