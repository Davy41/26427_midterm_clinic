package com.example.a26427_midterm_clinic.model;

public class Appointment {
    private int id;
    private int patientId;
    private String date;
    private String reason;

    public Appointment() {}

    public Appointment(int id, int patientId, String date, String reason) {
        this.id = id;
        this.patientId = patientId;
        this.date = date;
        this.reason = reason;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
