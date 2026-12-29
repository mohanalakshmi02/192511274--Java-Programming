
public class Main {

    // Patient Class
    static class Patient {
        int patientId;
        String patientName;
        int age;
        String patientType;

        Patient(int patientId, String patientName, int age, String patientType) {
            this.patientId = patientId;
            this.patientName = patientName;
            this.age = age;
            this.patientType = patientType;
        }

        void displayPatient() {
            System.out.println("PATIENT DETAILS");
            System.out.println("Patient ID: " + patientId);
            System.out.println("Patient Name: " + patientName);
            System.out.println("Age: " + age);
            System.out.println("Patient Type: " + patientType);
        }
    }

    // Doctor Class
    static class Doctor {
        int doctorId;
        String doctorName;
        String specialization;
        double consultationFee;

        Doctor(int doctorId, String doctorName,
               String specialization, double consultationFee) {
            this.doctorId = doctorId;
            this.doctorName = doctorName;
            this.specialization = specialization;
            this.consultationFee = consultationFee;
        }

        void displayDoctor() {
            System.out.println("\nDOCTOR DETAILS");
            System.out.println("Doctor ID: " + doctorId);
            System.out.println("Doctor Name: " + doctorName);
            System.out.println("Specialization: " + specialization);
            System.out.printf("Consultation Fee: Rs.%.1f%n", consultationFee);
        }
    }

    // Appointment Class
    static class Appointment {
        int tokenNumber;
        String appointmentTime;
        Patient patient;
        Doctor doctor;

        Appointment(int tokenNumber, String appointmentTime,
                    Patient patient, Doctor doctor) {
            this.tokenNumber = tokenNumber;
            this.appointmentTime = appointmentTime;
            this.patient = patient;
            this.doctor = doctor;
        }

        void displayAppointment() {
            System.out.println("\nAPPOINTMENT DETAILS");
            System.out.println("Token Number: " + tokenNumber);
            System.out.println("Appointment Time: " + appointmentTime);
            System.out.println("Patient: " + patient.patientName);
            System.out.println("Doctor: " + doctor.doctorName);
        }
    }

    // Main Method
    public static void main(String[] args) {

        Patient patient = new Patient(
            101, "Arun", 65, "Senior Citizen"
        );

        Doctor doctor = new Doctor(
            201, "Dr. Kumar", "General Medicine", 250.0
        );

        Appointment appointment = new Appointment(
            1, "10:30 AM", patient, doctor
        );

        System.out.println("COMMUNITY HEALTH CENTRE");
        System.out.println("-----------------------\n");

        patient.displayPatient();
        doctor.displayDoctor();
        appointment.displayAppointment();
    }
}
