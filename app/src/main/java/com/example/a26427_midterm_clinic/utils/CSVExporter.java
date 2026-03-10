package com.example.a26427_midterm_clinic.utils;

import android.content.Context;
import android.os.Environment;
import com.example.a26427_midterm_clinic.model.Patient;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CSVExporter {
    public static String exportPatients(Context context, List<Patient> patients) throws IOException {
        File exportDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), "ClinicExports");
        if (!exportDir.exists()) exportDir.mkdirs();
        
        File file = new File(exportDir, "patients_" + System.currentTimeMillis() + ".csv");
        try (FileWriter writer = new FileWriter(file)) {
            writer.append("ID,Full Name,Phone,Gender,Birth Date\n");
            for (Patient p : patients) {
                writer.append(String.valueOf(p.getId())).append(",")
                      .append(p.getFullName()).append(",")
                      .append(p.getPhone()).append(",")
                      .append(p.getGender()).append(",")
                      .append(p.getBirthDate()).append("\n");
            }
        }
        return file.getAbsolutePath();
    }
}
