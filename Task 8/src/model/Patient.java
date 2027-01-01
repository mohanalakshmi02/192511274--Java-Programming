package model;

import java.util.Objects;

public abstract class Patient implements Notifiable {
    private final String patientId;
    private final String name;
    private final int age;
    private final boolean subsidyEligible;

    public Patient(String patientId, String name, int age) {
        this(patientId, name, age, false);
    }

    public Patient(String patientId, String name, int age, boolean subsidyEligible) {
        if (patientId == null || patientId.isBlank())
            throw new IllegalArgumentException("Patient ID cannot be blank.");
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Patient name cannot be blank.");
        if (age < 0 || age > 120)
            throw new IllegalArgumentException("Age must be between 0 and 120.");
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.subsidyEligible = subsidyEligible;
    }

    public String getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public boolean isSubsidyEligible() { return subsidyEligible; }

    public abstract int calculatePriority();

    @Override
    public void sendNotification(String message) {
        System.out.println("Notification to " + name + ": " + message);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Patient)) return false;
        Patient other = (Patient) obj;
        return patientId.equals(other.patientId);
    }

    @Override
    public int hashCode() { return Objects.hash(patientId); }
}
