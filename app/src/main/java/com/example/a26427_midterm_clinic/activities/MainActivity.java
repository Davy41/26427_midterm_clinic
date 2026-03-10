package com.example.a26427_midterm_clinic.activities;

import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.a26427_midterm_clinic.R;
import com.example.a26427_midterm_clinic.utils.NetworkReceiver;

public class MainActivity extends AppCompatActivity {
    private NetworkReceiver networkReceiver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SharedPreferences prefs = getSharedPreferences("ClinicPrefs", MODE_PRIVATE);
        if (!prefs.contains("clinicName")) {
            prefs.edit().putString("clinicName", "Rejuv Clinic").putString("defaultFee", "50.0").apply();
        }

        TextView clinicName = findViewById(R.id.tvClinicName);
        clinicName.setText("Clinic Name: " + prefs.getString("clinicName", "Rejuv Clinic"));

        findViewById(R.id.btnPatients).setOnClickListener(v -> startActivity(new Intent(this, PatientActivity.class)));
        findViewById(R.id.btnAppointments).setOnClickListener(v -> startActivity(new Intent(this, AppointmentActivity.class)));
        findViewById(R.id.btnConsultations).setOnClickListener(v -> startActivity(new Intent(this, ConsultationActivity.class)));
        findViewById(R.id.btnPatientList).setOnClickListener(v -> startActivity(new Intent(this, PatientListActivity.class)));

        networkReceiver = new NetworkReceiver();
    }

    @Override
    protected void onResume() {
        super.onResume();
        registerReceiver(networkReceiver, new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION));
    }

    @Override
    protected void onPause() {
        super.onPause();
        unregisterReceiver(networkReceiver);
    }
}
