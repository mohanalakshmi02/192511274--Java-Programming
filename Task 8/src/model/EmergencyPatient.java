package model;

public class EmergencyPatient extends Patient {
    public EmergencyPatient(String id, String name, int age, boolean subsidy) {
        super(id, name, age, subsidy);
    }

    @Override
    public int calculatePriority() { return 4; }
}
