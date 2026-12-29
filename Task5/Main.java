
class HealthCentre {

    // Static variables shared by all branches
    static int tokenNumber = 100;
    static int registeredPatients = 0;

    // Instance variable
    String branchName;

    HealthCentre(String branchName) {
        this.branchName = branchName;
    }

    // Static method
    static int generateToken() {
        tokenNumber++;
        return tokenNumber;
    }

    static void registerPatient() {
        registeredPatients++;
    }

    static void displayCount() {
        System.out.println("Registered Patients: "
                + registeredPatients);
    }

    void displayBranch() {
        System.out.println("Branch Name: " + branchName);
    }
}

class PatientRecord {

    String patientName;

    PatientRecord(String patientName) {
        this.patientName = patientName;
    }

    void display() {
        System.out.println("Patient Name: " + patientName);
    }
}

public class Main {

    public static void main(String[] args) {

        System.out.println("COMMUNITY HEALTH CENTRE");
        System.out.println("-----------------------");

        // Creating branch objects
        HealthCentre branch1 =
                new HealthCentre("Chennai Branch");

        HealthCentre branch2 =
                new HealthCentre("Madurai Branch");

        System.out.println("\nBRANCH DETAILS");
        branch1.displayBranch();
        branch2.displayBranch();

        // Static token generation
        System.out.println("\nTOKEN GENERATION");

        System.out.println("Token: "
                + HealthCentre.generateToken());

        HealthCentre.registerPatient();

        System.out.println("Token: "
                + HealthCentre.generateToken());

        HealthCentre.registerPatient();

        // Display registered patient count
        System.out.println("\nPATIENT REGISTRATION");
        HealthCentre.displayCount();

        // Object life cycle
        System.out.println("\nOBJECT LIFE CYCLE");

        PatientRecord p1 =
                new PatientRecord("Arun");

        p1.display();

        // Removing object reference
        p1 = null;

        System.out.println(
                "Patient object reference is removed.");

        System.out.println(
                "Object is now eligible for garbage collection.");
    }
}
