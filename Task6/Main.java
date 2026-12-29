
class Patient {

    int patientId;
    String patientName;
    int age;

    Patient(int patientId, String patientName, int age) {

        if (patientId <= 0 || patientName == null
                || patientName.trim().isEmpty()
                || age <= 0 || age > 120) {
            throw new IllegalArgumentException("Invalid patient details");
        }

        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;

        System.out.println("Patient Constructor Called");
    }

    void displayDetails() {

        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
    }
}

// Child class 1
class WalkInPatient extends Patient {

    int tokenNumber;

    WalkInPatient(int id, String name, int age, int tokenNumber) {

        super(id, name, age);

        if (tokenNumber <= 0) {
            throw new IllegalArgumentException("Invalid token number");
        }

        this.tokenNumber = tokenNumber;

        System.out.println("WalkInPatient Constructor Called");
    }

    @Override
    void displayDetails() {

        super.displayDetails();

        System.out.println("Token Number: " + tokenNumber);
        System.out.println("Category: Walk-in Patient");
    }
}

// Child class 2
class AppointmentPatient extends Patient {

    String appointmentTime;

    AppointmentPatient(int id, String name, int age,
                       String appointmentTime) {

        super(id, name, age);

        if (appointmentTime == null || appointmentTime.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid appointment time");
        }

        this.appointmentTime = appointmentTime;

        System.out.println("AppointmentPatient Constructor Called");
    }

    @Override
    void displayDetails() {

        super.displayDetails();

        System.out.println("Appointment Time: " + appointmentTime);
        System.out.println("Category: Appointment Patient");
    }
}

// Child class 3
class EmergencyPatient extends Patient {

    String emergencyLevel;

    EmergencyPatient(int id, String name, int age,
                     String emergencyLevel) {

        super(id, name, age);

        if (emergencyLevel == null || emergencyLevel.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid emergency level");
        }

        this.emergencyLevel = emergencyLevel;

        System.out.println("EmergencyPatient Constructor Called");
    }

    @Override
    void displayDetails() {

        super.displayDetails();

        System.out.println("Emergency Level: " + emergencyLevel);
        System.out.println("Category: Emergency Patient");
    }
}

public class Main {

    public static void main(String[] args) {

        System.out.println("COMMUNITY HEALTH CENTRE");
        System.out.println("-----------------------");

        Patient p1 = new WalkInPatient(
                101, "Arun", 35, 1);

        Patient p2 = new AppointmentPatient(
                102, "Meena", 28, "10:30 AM");

        Patient p3 = new EmergencyPatient(
                103, "Ravi", 60, "High");

        System.out.println("\nWALK-IN PATIENT");
        p1.displayDetails();

        System.out.println("\nAPPOINTMENT PATIENT");
        p2.displayDetails();

        System.out.println("\nEMERGENCY PATIENT");
        p3.displayDetails();
    }
}
