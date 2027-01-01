# Java Health-Centre Assignment

This repository contains Java programming tasks and the integrated Community Health-Centre Appointment and Queue Management System.

## Assignment Tasks 1–6
- Task 1: Problem analysis and candidate classes
- Task 2: Data types, jagged arrays and validation
- Task 3: Appointment slot allocation and waiting-queue priority
- Task 4: Patient, Doctor, Appointment and Bill classes
- Task 5: Static members and object life cycle
- Task 6: Inheritance hierarchy and constructor order

## Assignment 1: Community Health-Centre Appointment and Queue Management System

### Requirements
- JDK 17 or later
- Visual Studio Code with Java Extension Pack (recommended)

### Project Structure
- `model`: Patient hierarchy, Doctor, Appointment, Bill and interfaces.
- `service`: Registration, appointment allocation and priority queue operations.
- `application`: Runnable demonstration.

### Implemented Features
- Patient registration with duplicate-ID validation.
- Appointment allocation and doctor/time conflict validation.
- Sequential token generation.
- Priority queue for emergency, appointment and walk-in patients.
- Bill calculation, tele-consultation charge and eligible-patient subsidy.
- Payment status and daily summary.

### Run Assignment 1
Open the Assignment 1 project folder in the terminal and run:

```powershell
javac -d out (Get-ChildItem -Path .\src -Recurse -Filter *.java).FullName
java -cp out application.Main
```

### Limitations
This is an in-memory academic prototype. Data is reset when the program exits. Persistent storage would require a database.