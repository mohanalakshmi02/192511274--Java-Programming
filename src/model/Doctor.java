package model;

public class Doctor {
    private final String doctorId;
    private final String name;
    private final String specialization;
    private final double consultationFee;

    public Doctor(String doctorId, String name, String specialization, double consultationFee) {
        if (doctorId == null || doctorId.isBlank() || name == null || name.isBlank())
            throw new IllegalArgumentException("Doctor ID and name are required.");
        if (consultationFee < 0)
            throw new IllegalArgumentException("Fee cannot be negative.");
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    public String getDoctorId() { return doctorId; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public double getConsultationFee() { return consultationFee; }
}
