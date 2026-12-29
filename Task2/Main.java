
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // Patient information
        String patientId = "P101";
        int age = 65;
        String appointmentDateTime = "29-12-2026 10:30 AM";
        int tokenNumber = 101;
        double consultationFee = 250.50;
        boolean paymentStatus = true;

        // Array of doctors
        String[] doctors = {
            "Dr. Kumar",
            "Dr. Priya",
            "Dr. Ravi"
        };

        // Jagged array for doctor time slots
        String[][] timeSlots = {
            {"09:00 AM", "10:00 AM"},
            {"10:30 AM", "11:00 AM", "12:00 PM"},
            {"02:00 PM"}
        };

        // Jagged array for waiting lists
        String[][] waitingLists = {
            {"P101", "P102"},
            {"P103", "P104", "P105"},
            {"P106"}
        };

        // Input validation
        if (age <= 0 || age > 120) {
            System.out.println("Invalid age");
            return;
        }

        if (consultationFee < 0) {
            System.out.println("Invalid consultation fee");
            return;
        }

        if (patientId == null || patientId.isEmpty()) {
            System.out.println("Invalid patient ID");
            return;
        }

        // Display patient information
        System.out.println("COMMUNITY HEALTH CENTRE");
        System.out.println("-----------------------");

        System.out.println("\nPATIENT INFORMATION");
        System.out.println("Patient ID: " + patientId);
        System.out.println("Age: " + age);
        System.out.println("Appointment: " + appointmentDateTime);
        System.out.println("Token Number: " + tokenNumber);
        System.out.println("Consultation Fee: Rs." + consultationFee);
        System.out.println("Payment Status: " + paymentStatus);

        // Display doctors and their time slots
        System.out.println("\nDOCTOR INFORMATION");

        for (int i = 0; i < doctors.length; i++) {
            System.out.println("\nDoctor: " + doctors[i]);

            System.out.println("Available Slots: "
                    + Arrays.toString(timeSlots[i]));

            System.out.println("Waiting List: "
                    + Arrays.toString(waitingLists[i]));
        }
    }
}
