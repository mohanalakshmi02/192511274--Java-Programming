package service;

import java.time.LocalDateTime;
import java.util.*;
import model.*;

public class HealthCentreService {
    private final Map<String, Patient> patients = new LinkedHashMap<>();
    private final List<Doctor> doctors = new ArrayList<>();
    private final List<Appointment> appointments = new ArrayList<>();
    private final PriorityQueue<Patient> waitingQueue =
        new PriorityQueue<>((a, b) -> Integer.compare(b.calculatePriority(), a.calculatePriority()));
    private int nextToken = 1;

    public void addDoctor(Doctor doctor) {
        if (doctor == null) throw new IllegalArgumentException("Doctor is required.");
        doctors.add(doctor);
    }

    public void registerPatient(Patient patient) {
        if (patient == null) throw new IllegalArgumentException("Patient is required.");
        if (patients.containsKey(patient.getPatientId()))
            throw new IllegalArgumentException("Patient ID already exists.");
        patients.put(patient.getPatientId(), patient);
    }

    public int allocateAppointment(Patient patient, Doctor doctor, LocalDateTime dateTime,
                                   boolean teleConsultation) {
        if (!patients.containsKey(patient.getPatientId()))
            throw new IllegalArgumentException("Register patient before booking.");
        for (Appointment a : appointments) {
            if (a.getDoctor().getDoctorId().equals(doctor.getDoctorId())
                    && a.getDateTime().equals(dateTime))
                throw new IllegalArgumentException("Doctor already has an appointment at this time.");
        }
        int token = nextToken++;
        appointments.add(new Appointment(patient, doctor, dateTime, teleConsultation, token));
        patient.sendNotification("Appointment confirmed. Token: " + token);
        return token;
    }

    public void addToWaitingQueue(Patient patient) {
        if (!patients.containsKey(patient.getPatientId()))
            throw new IllegalArgumentException("Register patient before adding to queue.");
        waitingQueue.offer(patient);
    }

    public Patient serveNextPatient() {
        return waitingQueue.poll();
    }

    public Bill generateBill(Patient patient, Doctor doctor, boolean teleConsultation) {
        return new Bill(patient, doctor, teleConsultation);
    }

    public int getRegisteredPatientCount() { return patients.size(); }
    public int getAppointmentCount() { return appointments.size(); }
    public int getWaitingCount() { return waitingQueue.size(); }
}
