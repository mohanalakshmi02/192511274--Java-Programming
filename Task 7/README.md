# CSA09 – Assignment 1 – Task 7
## Override Behaviour and Use Polymorphism

### Aim
To demonstrate method overriding, method overloading, runtime polymorphism and important Object class methods in Java using the community health-centre scenario.

### Files
- `src/Main.java` – contains the Patient, SeniorPatient, EmergencyPatient and Main classes.

### Requirements
- Java JDK installed
- Visual Studio Code
- Java Extension Pack for VS Code (recommended)

### Run in VS Code
1. Extract the ZIP file.
2. Open the extracted `CSA09_Task7_Polymorphism` folder in VS Code.
3. Open `src/Main.java`.
4. Click **Run** above the `main` method. Alternatively, open the VS Code terminal and run:

   ```bash
   cd src
   javac Main.java
   java Main
   ```

### Concepts demonstrated
1. **Overriding:** `SeniorPatient` and `EmergencyPatient` override `calculatePriority()`.
2. **Overloading:** `calculatePriority()` and `calculatePriority(int)` have different parameter lists.
3. **Runtime polymorphism:** a `Patient[]` array stores parent and child objects. The method called depends on the actual object.
4. **@Override:** checks that a subclass method correctly overrides a parent method.
5. **final:** `displayBasicDetails()` cannot be overridden.
6. **equals() and hashCode():** patients are considered equal when their patient IDs match.

### Sample output
```text
COMMUNITY HEALTH CENTRE - PATIENT PRIORITY
------------------------------------------
ID: P101, Name: Anu, Age: 25
Priority: 1

ID: P102, Name: Ravi, Age: 67
Priority: 2

ID: P103, Name: Meena, Age: 40
Priority: 3

OVERLOADING EXAMPLE
Priority for age 65: 2
Priority for age 30: 1

EQUALS AND HASHCODE EXAMPLE
normal.equals(anotherP101): true
Same hash code: true

Program executed successfully.
```

Note: Priority values are illustrative for this assignment: normal = 1, senior = 2 and emergency = 3.
