package com.example.a26427_midterm_clinic.activities;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.a26427_midterm_clinic.R;
import com.example.a26427_midterm_clinic.dao.DatabaseHelper;
import com.example.a26427_midterm_clinic.model.Patient;
import com.example.a26427_midterm_clinic.utils.CSVExporter;
import java.util.List;

public class PatientListActivity extends AppCompatActivity {
    private DatabaseHelper db;
    private List<Patient> patients;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient_list);

        db = new DatabaseHelper(this);
        patients = db.getAllPatients();

        ListView listView = findViewById(R.id.lvPatients);
        listView.setAdapter(new PatientAdapter());

        findViewById(R.id.btnExportCSV).setOnClickListener(v -> {
            try {
                String path = CSVExporter.exportPatients(this, patients);
                Toast.makeText(this, "Exported to: " + path, Toast.LENGTH_LONG).show();
            } catch (Exception e) {
                Toast.makeText(this, "Export failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    class PatientAdapter extends BaseAdapter {
        @Override
        public int getCount() { return patients.size(); }

        @Override
        public Object getItem(int position) { return patients.get(position); }

        @Override
        public long getItemId(int position) { return patients.get(position).getId(); }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(PatientListActivity.this).inflate(R.layout.list_item_patient, parent, false);
            }

            Patient patient = patients.get(position);
            ((TextView) convertView.findViewById(R.id.tvPatientName)).setText(patient.getFullName());
            ((TextView) convertView.findViewById(R.id.tvPatientPhone)).setText(patient.getPhone());
            ((TextView) convertView.findViewById(R.id.tvPatientGender)).setText(patient.getGender());
            ((TextView) convertView.findViewById(R.id.tvPatientBirthDate)).setText(patient.getBirthDate());
            
            int appointmentCount = db.getAppointmentCountForPatient(patient.getId());
            ((TextView) convertView.findViewById(R.id.tvAppointmentCount)).setText("Appointments: " + appointmentCount);

            return convertView;
        }
    }
}
