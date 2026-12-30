# Hospital Management System

![Java](https://img.shields.io/badge/Java-22-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Apache-Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
![OOP](https://img.shields.io/badge/Programming-OOP-blue?style=flat-square)
![CLI](https://img.shields.io/badge/Interface-CLI-green?style=flat-square)

## Overview

Hospital Management System is a Java-based academic
project designed to simulate patient management,
hospital resource allocation, and treatment workflows.

The application organizes patients according to urgency
and waiting time, assigns available hospital resources,
records treatment information, and calculates hospital
performance statistics.

The project demonstrates object-oriented programming,
priority-based scheduling, resource management,
data structures, and file handling.

## Features

- Patient registration with personal information.
- Four configurable urgency levels.
- Priority-based patient queue.
- Waiting-time-based priority calculation.
- Allocation of doctors and nurses.
- Allocation of hospital rooms and medical equipment.
- Patient treatment and recovery tracking.
- Treatment history management.
- Average waiting time statistics.
- Total treated patient statistics.
- Export of remaining queued patients to a text file.

## Technologies Used

- Java 22
- Apache Maven
- IntelliJ IDEA
- Object-Oriented Programming
- Java Date and Time API
- Java I/O
- Command-Line Interface

## Project Structure

```text
Hospital/
└── Hospital/
    ├── pom.xml
    ├── pacientet.txt
    └── src/
        └── main/
            └── java/
                └── org/
                    └── hospital/
                        ├── Hospital.java
                        ├── HospitalSimulation.java
                        ├── Patient.java
                        └── TreatmentRecord.java
```

## Class Responsibilities

| Class | Responsibility |
|---|---|
| Hospital.java | Manages the patient queue, resource allocation, treatment operations, and statistics. |
| HospitalSimulation.java | Provides the main application entry point and handles user input. |
| Patient.java | Represents patient information, urgency, priority, treatment phases, and history. |
| TreatmentRecord.java | Stores treatment phase information, timestamps, and notes. |

## Patient Urgency Levels

| Level | Urgency | Base Priority |
|---|---|---|
| 0 | LOW | 0 |
| 1 | MEDIUM | 10 |
| 2 | HIGH | 20 |
| 3 | CRITICAL | 30 |

The application calculates the patient priority using:

    Priority Score = Urgency Level × 10 + Waiting Time

Patients are inserted into the queue according to
their calculated priority scores.

This is a simplified educational scheduling model,
not a clinically validated triage system.

## Patient Treatment Phases

The patient model defines four treatment phases:

- WAITING
- DIAGNOSIS
- TREATMENT
- RECOVERY

The current simulation moves patients from waiting
to treatment and then recovery.

## Resource Management

The simulation includes:

- 3 doctors
- 2 nurses
- 3 hospital rooms
- 2 medical devices

Each treatment requires one available resource
from each category.

Resources are released after successful treatment.

## How It Works

1. The user registers a patient.
2. The patient receives an urgency level.
3. A priority score is calculated.
4. The patient is inserted into the queue.
5. The system selects the next patient.
6. Hospital resources are assigned.
7. The treatment is simulated.
8. Treatment information is recorded in memory.
9. Hospital resources are released.
10. Hospital performance statistics are displayed.

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 22
- Apache Maven

### Installation

1. Download the repository using Code > Download ZIP.
2. Extract the downloaded archive.
3. Open the inner Hospital directory containing pom.xml.
4. Compile the project:

```bash
mvn compile
```

5. Run the application:

```bash
java -cp target/classes org.hospital.HospitalSimulation
```

Alternatively, open the Maven project in IntelliJ IDEA
and run the main method in HospitalSimulation.java.

## Output

The application displays:

- Registered patients
- Patient priority scores
- Current patient queue
- Assigned hospital resources
- Treatment status
- Total treated patients
- Average waiting time

The file `pacientet.txt` stores patients remaining
in the queue at the time of export.

## Concepts Demonstrated

- Object-Oriented Programming
- Classes and Objects
- Encapsulation
- Arrays and Dynamic Array Resizing
- Priority-Based Scheduling
- Resource Allocation
- Date and Time Management
- Exception Handling
- File Writing

## Future Improvements

- Graphical user interface.
- Database integration.
- Automated unit testing.
- Improved input validation.
- More accurate waiting time calculation.
- Dynamic patient queue reordering.
- Secure patient record management.
- Role-based access control.

## Disclaimer

This project is an educational software simulation.
It is not intended for clinical use or the processing
of real patient information.


## Portfolio

**Lirgita Goga**

Computer Engineering Student

Polytechnic University of Tirana

[GitHub Profile](https://github.com/Lirgita)
