package model;

import java.time.LocalDateTime;

public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final LocalDateTime dateTime;
    private final boolean teleConsultation;
    private final int tokenNumber;

    public Appointment(Patient patient, Doctor doctor, LocalDateTime dateTime,
                       boolean teleConsultation, int tokenNumber) {
        if (patient == null || doctor == null || dateTime == null)
            throw new IllegalArgumentException("Patient, doctor and date/time are required.");
        if (tokenNumber <= 0) throw new IllegalArgumentException("Token must be positive.");
        this.patient = patient;
        this.doctor = doctor;
        this.dateTime = dateTime;
        this.teleConsultation = teleConsultation;
        this.tokenNumber = tokenNumber;
    }

    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public LocalDateTime getDateTime() { return dateTime; }
    public boolean isTeleConsultation() { return teleConsultation; }
    public int getTokenNumber() { return tokenNumber; }
}
