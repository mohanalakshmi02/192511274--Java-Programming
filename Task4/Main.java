
class Person {
    String name;

    Person(String name) {
        this.name = name;
    }
}

class Patient extends Person {
    int patientId;
    int age;

    Patient(int patientId, String name, int age) {
        super(name);

        if (patientId <= 0 || age <= 0 || age > 120) {
            throw new IllegalArgumentException("Invalid patient details");
        }

        this.patientId = patientId;
        this.age = age;
    }

    void displayPatient() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Doctor {
    int doctorId;
    String doctorName;
    String specialization;

    Doctor(int doctorId, String doctorName, String specialization) {
        if (doctorId <= 0 || doctorName == null || doctorName.trim().isEmpty()
                || specialization == null || specialization.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid doctor details");
        }

        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.specialization = specialization;
    }

    void displayDoctor() {
        System.out.println("Doctor ID: " + doctorId);
        System.out.println("Doctor Name: " + doctorName);
        System.out.println("Specialization: " + specialization);
    }
}

class Appointment {
    int tokenNumber;
    String appointmentTime;
    Patient patient;
    Doctor doctor;

    // Constructor 1
    Appointment(int tokenNumber, String appointmentTime,
                Patient patient, Doctor doctor) {

        if (tokenNumber <= 0 || appointmentTime == null
                || appointmentTime.trim().isEmpty()
                || patient == null || doctor == null) {
            throw new IllegalArgumentException("Invalid appointment details");
        }

        this.tokenNumber = tokenNumber;
        this.appointmentTime = appointmentTime;
        this.patient = patient;
        this.doctor = doctor;
    }

    // Constructor 2 - Constructor overloading
    Appointment(int tokenNumber, Patient patient, Doctor doctor) {
        this(tokenNumber, "Not Scheduled", patient, doctor);
    }

    void displayAppointment() {
        System.out.println("Token Number: " + tokenNumber);
        System.out.println("Appointment Time: " + appointmentTime);
        System.out.println("Patient: " + patient.name);
        System.out.println("Doctor: " + doctor.doctorName);
    }
}

class Bill {
    int billNumber;
    double consultationFee;

    Bill(int billNumber, double consultationFee) {
        if (billNumber <= 0 || consultationFee < 0) {
            throw new IllegalArgumentException("Invalid bill details");
        }

        this.billNumber = billNumber;
        this.consultationFee = consultationFee;
    }

    // Overloaded constructor
    Bill(int billNumber) {
        this(billNumber, 0.0);
    }

    void displayBill() {
        System.out.println("Bill Number: " + billNumber);
        System.out.println("Consultation Fee: Rs." + consultationFee);
    }
}

public class Main {

    public static void main(String[] args) {

        Patient p1 = new Patient(101, "Arun", 45);

        Doctor d1 = new Doctor(
                201, "Dr. Kumar", "General Medicine");

        Appointment a1 = new Appointment(
                1, "10:30 AM", p1, d1);

        Bill b1 = new Bill(501, 250.00);

        System.out.println("COMMUNITY HEALTH CENTRE");
        System.out.println("-----------------------");

        System.out.println("\nPATIENT DETAILS");
        p1.displayPatient();

        System.out.println("\nDOCTOR DETAILS");
        d1.displayDoctor();

        System.out.println("\nAPPOINTMENT DETAILS");
        a1.displayAppointment();

        System.out.println("\nBILL DETAILS");
        b1.displayBill();
    }
}
