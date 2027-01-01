package application;

import java.time.LocalDateTime;
import model.*;
import service.HealthCentreService;

public class Main {
    public static void main(String[] args) {
        HealthCentreService centre = new HealthCentreService();
        Doctor doctor = new Doctor("D01", "Dr. Meera", "General Medicine", 500.00);
        centre.addDoctor(doctor);

        Patient regular = new WalkInPatient("P101", "Arun", 25, false);
        Patient senior = new AppointmentPatient("P102", "Lakshmi", 67, true);
        Patient emergency = new EmergencyPatient("P103", "Kumar", 45, false);

        centre.registerPatient(regular);
        centre.registerPatient(senior);
        centre.registerPatient(emergency);

        int token = centre.allocateAppointment(
            senior, doctor, LocalDateTime.of(2027, 1, 2, 10, 0), true);

        centre.addToWaitingQueue(regular);
        centre.addToWaitingQueue(senior);
        centre.addToWaitingQueue(emergency);

        System.out.println("\\n--- Waiting queue order ---");
        Patient next;
        while ((next = centre.serveNextPatient()) != null) {
            System.out.println(next.getName() + " | priority " + next.calculatePriority());
        }

        Bill bill = centre.generateBill(senior, doctor, true);
        System.out.printf("%nBill for %s (token %d): Rs. %.2f%n",
                senior.getName(), token, bill.calculateFee());
        bill.markPaid();
        System.out.println("Payment status: " + (bill.isPaid() ? "PAID" : "PENDING"));

        System.out.println("\\nDaily summary");
        System.out.println("Registered patients: " + centre.getRegisteredPatientCount());
        System.out.println("Appointments: " + centre.getAppointmentCount());
        System.out.println("Patients remaining in queue: " + centre.getWaitingCount());
    }
}
