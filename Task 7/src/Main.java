import java.util.Objects;

class Patient {
    private final String patientId;
    private final String name;
    private final int age;

    public Patient(String patientId, String name, int age) {
        if (patientId == null || patientId.isBlank()) {
            throw new IllegalArgumentException("Patient ID cannot be blank.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Patient name cannot be blank.");
        }
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Age must be between 0 and 120.");
        }

        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }

    // Method used by subclasses. The default priority is 1.
    public int calculatePriority() {
        return 1;
    }

    // Overloaded method: same name, different parameter list.
    public int calculatePriority(int patientAge) {
        return patientAge >= 60 ? 2 : 1;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // final method cannot be overridden by subclasses.
    public final void displayBasicDetails() {
        System.out.println("ID: " + patientId + ", Name: " + name + ", Age: " + age);
    }

    // Two patients are considered equal when their IDs are equal.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Patient)) return false;
        Patient other = (Patient) obj;
        return patientId.equals(other.patientId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(patientId);
    }
}

class SeniorPatient extends Patient {
    public SeniorPatient(String patientId, String name, int age) {
        super(patientId, name, age);
    }

    @Override
    public int calculatePriority() {
        return 2;
    }
}

class EmergencyPatient extends Patient {
    public EmergencyPatient(String patientId, String name, int age) {
        super(patientId, name, age);
    }

    @Override
    public int calculatePriority() {
        return 3;
    }
}

public class Main {
    public static void main(String[] args) {
        Patient normal = new Patient("P101", "Anu", 25);
        Patient senior = new SeniorPatient("P102", "Ravi", 67);
        Patient emergency = new EmergencyPatient("P103", "Meena", 40);

        System.out.println("COMMUNITY HEALTH CENTRE - PATIENT PRIORITY");
        System.out.println("------------------------------------------");

        // Parent-type array demonstrates runtime polymorphism.
        Patient[] waitingQueue = {normal, senior, emergency};

        for (Patient patient : waitingQueue) {
            patient.displayBasicDetails();
            System.out.println("Priority: " + patient.calculatePriority());
            System.out.println();
        }

        // Compile-time polymorphism through method overloading.
        System.out.println("OVERLOADING EXAMPLE");
        System.out.println("Priority for age 65: " + normal.calculatePriority(65));
        System.out.println("Priority for age 30: " + normal.calculatePriority(30));

        // Demonstrate equals() and hashCode().
        System.out.println("\nEQUALS AND HASHCODE EXAMPLE");
        Patient anotherP101 = new Patient("P101", "Anu Updated", 25);
        System.out.println("normal.equals(anotherP101): " + normal.equals(anotherP101));
        System.out.println("Same hash code: " +
                (normal.hashCode() == anotherP101.hashCode()));

        System.out.println("\nProgram executed successfully.");
    }
}
