package model;

public class Bill implements Payable {
    private final Patient patient;
    private final Doctor doctor;
    private final boolean teleConsultation;
    private final double subsidyRate;
    private boolean paid;

    public Bill(Patient patient, Doctor doctor, boolean teleConsultation) {
        if (patient == null || doctor == null)
            throw new IllegalArgumentException("Patient and doctor are required.");
        this.patient = patient;
        this.doctor = doctor;
        this.teleConsultation = teleConsultation;
        this.subsidyRate = 0.20;
        this.paid = false;
    }

    @Override
    public double calculateFee() {
        double fee = doctor.getConsultationFee();
        if (teleConsultation) fee += 50.0;
        if (patient.isSubsidyEligible()) fee *= (1.0 - subsidyRate);
        return Math.round(fee * 100.0) / 100.0;
    }

    public void markPaid() {
        if (!Payable.isValidPayment(calculateFee()))
            throw new IllegalStateException("Invalid payment amount.");
        paid = true;
    }

    public boolean isPaid() { return paid; }
    public Patient getPatient() { return patient; }
}
