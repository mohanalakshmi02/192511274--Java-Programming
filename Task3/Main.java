
class QueuePatient {
    String name;
    boolean emergency;
    boolean seniorCitizen;

    QueuePatient(String name, boolean emergency, boolean seniorCitizen) {
        this.name = name;
        this.emergency = emergency;
        this.seniorCitizen = seniorCitizen;
    }

    int getPriority() {
        if (emergency) {
            return 1;
        } else if (seniorCitizen) {
            return 2;
        } else {
            return 3;
        }
    }
}

public class Main {

    public static void main(String[] args) {

        // Available appointment slots
        String[] slots = {
            "09:00 AM",
            "10:00 AM",
            "11:00 AM"
        };

        boolean[] booked = {true, false, false};

        System.out.println("COMMUNITY HEALTH CENTRE");
        System.out.println("-----------------------");

        System.out.println("\nAPPOINTMENT SLOT ALLOCATION");

        boolean slotFound = false;

        for (int i = 0; i < slots.length; i++) {

            if (!booked[i]) {
                booked[i] = true;

                System.out.println("Allocated Slot: " + slots[i]);

                slotFound = true;
                break;
            }
        }

        if (!slotFound) {
            System.out.println("No appointment slot available.");
        }

        // Waiting queue
        QueuePatient[] patients = {
            new QueuePatient("Arun", false, false),
            new QueuePatient("Meena", false, true),
            new QueuePatient("Ravi", true, false)
        };

        System.out.println("\nPATIENT PRIORITY SELECTION");

        if (patients.length == 0) {
            System.out.println("Waiting queue is empty.");
            return;
        }

        int selected = 0;

        for (int i = 1; i < patients.length; i++) {

            if (patients[i].getPriority()
                    < patients[selected].getPriority()) {

                selected = i;
            }
        }

        System.out.println("Next Patient: " + patients[selected].name);
        System.out.println("Priority: " + patients[selected].getPriority());

        System.out.println("\nPriority Rules:");
        System.out.println("1 - Emergency Patient");
        System.out.println("2 - Senior Citizen");
        System.out.println("3 - Normal Patient");
    }
}
