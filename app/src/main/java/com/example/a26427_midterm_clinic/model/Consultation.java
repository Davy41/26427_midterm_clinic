package com.example.a26427_midterm_clinic.model;

public class Consultation {
    private int id;
    private int appointmentId;
    private String diagnosis;
    private String prescription;
    private double fee;

    public Consultation() {}

    public Consultation(int id, int appointmentId, String diagnosis, String prescription, double fee) {
        this.id = id;
        this.appointmentId = appointmentId;
        this.diagnosis = diagnosis;
        this.prescription = prescription;
        this.fee = fee;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getAppointmentId() { return appointmentId; }
    public void setAppointmentId(int appointmentId) { this.appointmentId = appointmentId; }
    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }
    public String getPrescription() { return prescription; }
    public void setPrescription(String prescription) { this.prescription = prescription; }
    public double getFee() { return fee; }
    public void setFee(double fee) { this.fee = fee; }
}
