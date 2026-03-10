package com.example.a26427_midterm_clinic.activities;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.a26427_midterm_clinic.R;
import com.example.a26427_midterm_clinic.dao.DatabaseHelper;
import com.example.a26427_midterm_clinic.model.Appointment;
import com.example.a26427_midterm_clinic.model.Consultation;
import java.util.ArrayList;
import java.util.List;

public class ConsultationActivity extends AppCompatActivity {
    private Spinner spAppointment;
    private EditText etDiagnosis, etPrescription, etFee;
    private CheckBox cbFollowUp;
    private DatabaseHelper db;
    private List<Appointment> appointments;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_consultation);

        db = new DatabaseHelper(this);
        spAppointment = findViewById(R.id.spAppointment);
        etDiagnosis = findViewById(R.id.etDiagnosis);
        etPrescription = findViewById(R.id.etPrescription);
        etFee = findViewById(R.id.etFee);
        cbFollowUp = findViewById(R.id.cbFollowUp);

        SharedPreferences prefs = getSharedPreferences("ClinicPrefs", MODE_PRIVATE);
        etFee.setText(prefs.getString("defaultFee", "50.0"));

        appointments = db.getAllAppointments();
        List<String> appointmentList = new ArrayList<>();
        appointmentList.add("Select Appointment");
        for (Appointment a : appointments) appointmentList.add("Appointment #" + a.getId() + " - " + a.getDate());

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, appointmentList);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spAppointment.setAdapter(adapter);

        findViewById(R.id.btnSaveConsultation).setOnClickListener(v -> saveConsultation());
    }

    private void saveConsultation() {
        int appointmentPos = spAppointment.getSelectedItemPosition();
        String diagnosis = etDiagnosis.getText().toString().trim();
        String prescription = etPrescription.getText().toString().trim();
        String feeStr = etFee.getText().toString().trim();

        if (appointmentPos == 0 || diagnosis.isEmpty() || prescription.isEmpty() || feeStr.isEmpty()) {
            Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double fee = Double.parseDouble(feeStr);
            if (cbFollowUp.isChecked()) prescription += " [Follow-up Required]";
            
            Consultation consultation = new Consultation(0, appointments.get(appointmentPos - 1).getId(), diagnosis, prescription, fee);
            long result = db.insertConsultation(consultation);
            Toast.makeText(this, result > 0 ? "Consultation saved successfully" : "Failed to save consultation", Toast.LENGTH_SHORT).show();
            if (result > 0) finish();
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Fee must be a valid number", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
