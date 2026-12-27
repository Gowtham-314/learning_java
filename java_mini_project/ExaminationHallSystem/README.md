<div align="center">

# Examination Hall & Seating Allocation System

### A Java-based examination management and automated seating allocation application

<p>
  <img src="https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/JDK-17%2B-blue?style=for-the-badge" alt="JDK 17+">
  <img src="https://img.shields.io/badge/Interface-Console-lightgrey?style=for-the-badge" alt="Console application">
  <img src="https://img.shields.io/badge/Build-No%20external%20libraries-success?style=for-the-badge" alt="No external libraries">
</p>

**Organize examinations. Manage halls. Allocate seats. Generate reports.**

</div>

---

## Contents

- [Project Overview](#-project-overview)
- [Key Features](#-key-features)
- [Application Modules](#-application-modules)
- [Project Structure](#-project-structure)
- [Technology Stack](#-technology-stack)
- [Getting Started](#-getting-started)
- [How to Use](#-how-to-use)
- [Seat Allocation Logic](#-seat-allocation-logic)
- [Java Concepts Demonstrated](#-java-concepts-demonstrated)
- [Validation and Error Handling](#-validation-and-error-handling)
- [Current Limitations](#-current-limitations)
- [Future Enhancements](#-future-enhancements)

---

## 📌 Project Overview

The **Examination Hall & Seating Allocation System** is a menu-driven Java application designed to simplify examination administration.

It provides a central place to register students, maintain examination details, manage examination halls, allocate seats according to hall capacity, record attendance, and generate useful examination reports.

The application is intended as an academic project to demonstrate core Java and object-oriented programming concepts through a practical use case.

## ✨ Key Features

| Module | Features |
|---|---|
| 👨‍🎓 Student Management | Register students, view student records, prevent duplicate USNs |
| 📝 Examination Management | Add examinations with subject, date, session and semester |
| 🏫 Hall Management | Add halls, maintain seating capacity and facilities |
| 💺 Seat Allocation | Allocate students to halls using seat arrays |
| 🎟️ Hall Tickets | Generate student-wise hall ticket details |
| 📋 Seating Lists | View room-wise seat assignments |
| ☑️ Attendance | Mark and display student attendance |
| 📊 Utilization Reports | View allocated seats and hall utilization percentages |
| ⚠️ Capacity Validation | Reject allocation when total hall capacity is insufficient |

## 🧩 Application Modules

### 1. Student Management
- Register a student with USN, name, department and semester.
- Display all registered students.
- Check for duplicate USNs.

### 2. Examination Management
- Add an examination with a unique examination ID.
- Store subject, date, session and semester.
- Track examination status using an enum.

### 3. Examination Hall Management
- Add halls with room number, seating capacity and facilities.
- Display hall details.
- Calculate the total available capacity.

### 4. Seating Allocation
- Select students whose semester matches the examination semester.
- Sort eligible students by USN.
- Allocate seats across the available halls.
- Validate total seating capacity before allocation.
- Prevent a second allocation for the same examination.
- Run allocation requests on a separate thread.

### 5. Reports and Attendance
- Generate student-wise hall ticket information.
- Display room-wise seating lists.
- Mark students present or absent.
- Generate attendance and hall utilization reports.

## 🗂️ Project Structure

`Main.java` is intentionally kept outside the `src` folder. The supporting Java classes are stored inside `src`.

```text
ExaminationHallSystem/
│
├── Main.java
│
├── src/
│   ├── Student.java
│   ├── Examination.java
│   ├── ExaminationHall.java
│   ├── SeatAllocation.java
│   ├── SeatAssignment.java
│   ├── StudentManager.java
│   ├── ExamManager.java
│   ├── HallManager.java
│   ├── ReportGenerator.java
│   ├── ExamSession.java
│   ├── ExamStatus.java
│   ├── SeatAllocationOperations.java
│   └── CapacityExceededException.java
│
└── README.md
```

### Class Responsibilities

| File | Responsibility |
|---|---|
| `Main.java` | Application entry point and main menu |
| `Student.java` | Stores individual student details |
| `Examination.java` | Stores examination information |
| `ExaminationHall.java` | Stores hall details and capacity |
| `SeatAssignment.java` | Represents one student's assigned seat |
| `StudentManager.java` | Registers and displays students |
| `ExamManager.java` | Adds, searches and displays examinations |
| `HallManager.java` | Adds and displays halls; calculates capacity |
| `SeatAllocation.java` | Performs seat allocation and attendance updates |
| `ReportGenerator.java` | Generates hall tickets and reports |
| `ExamSession.java` | Defines MORNING, AFTERNOON and EVENING sessions |
| `ExamStatus.java` | Defines UPCOMING, ONGOING and COMPLETED states |
| `SeatAllocationOperations.java` | Defines the seat allocation contract |
| `CapacityExceededException.java` | Handles insufficient seating capacity |

## 🛠️ Technology Stack

| Technology | Usage |
|---|---|
| Java | Core application development |
| JDK 17 or later | Compilation and execution |
| OOP | Classes, objects and encapsulation |
| Java Arrays | Seat storage during allocation |
| ArrayList | Managing students, exams and halls |
| Enum | Examination sessions and status |
| Interface | Allocation operation contract |
| Custom Exception | Capacity validation |
| Multithreading | Running allocation requests |
| Java Time API | Examination dates |

**External dependencies:** None.

## 🚀 Getting Started

### Prerequisites

Install **JDK 17 or later** and ensure `java` and `javac` are available from your terminal.

Verify the installation:

```bash
java -version
javac -version
```

### 1. Download or clone the project

Download the project ZIP and extract it to a folder on your computer.

### 2. Open the project folder

Open a terminal in the extracted `ExaminationHallSystem` directory.

### 3. Compile the application

Because `Main.java` is outside `src`, include both locations in the compile command:

```bash
javac -d out src/*.java Main.java
```

### 4. Run the application

```bash
java -cp out Main
```

### Run using an IDE

You can also open the project folder in IntelliJ IDEA, Eclipse or Visual Studio Code. Configure the JDK and run the root-level `Main.java` file.

## 🖥️ How to Use

When the application starts, the main menu provides these operations:

```text
=============================================
  EXAMINATION HALL AND SEATING SYSTEM
=============================================

1. Student Management
2. Examination Management
3. Hall Management
4. Allocate Seats
5. Generate Hall Tickets
6. Room-wise Seating List
7. Mark Attendance
8. Attendance Sheet
9. Hall Utilization Report
10. Unallocated Students
11. Exit

Enter choice:
```

### Recommended first-time workflow

Follow this order when testing the application:

1. **Register students** — add students with valid USNs and semester details.
2. **Add an examination** — enter the exam ID, subject, date, session and semester.
3. **Add examination halls** — enter room numbers, capacities and facilities.
4. **Allocate seats** — choose the examination and run the allocation.
5. **Generate hall tickets** — view each allocated student's exam and seat details.
6. **View seating lists** — check the students assigned to each room.
7. **Mark attendance** — record whether an allocated student is present.
8. **Generate reports** — view attendance and hall utilization.

> **Important:** Register students and add halls before attempting seat allocation. The examination semester determines which students are eligible for that examination.

## 💺 Seat Allocation Logic

The allocation process follows this sequence:

```mermaid
flowchart TD
    A([Start allocation]) --> B[Select examination]
    B --> C[Find students matching exam semester]
    C --> D[Sort eligible students by USN]
    D --> E[Calculate total hall capacity]
    E --> F{Capacity sufficient?}
    F -- No --> G[Raise capacity exception]
    G --> H([Allocation stopped])
    F -- Yes --> I[Create seat arrays for halls]
    I --> J[Assign one student to each available seat]
    J --> K[Store seat assignments]
    K --> L([Allocation completed])
```

### Allocation rules

- Students are selected by matching their semester with the examination semester.
- Eligible students are sorted by USN before allocation.
- Each hall has a seat array sized to its capacity.
- Each seat is assigned to one student.
- Allocation is rejected if the combined capacity of all halls is too small.
- A second allocation for the same examination is prevented.

## ☕ Java Concepts Demonstrated

This project brings together several important Java concepts:

| Concept | Implementation |
|---|---|
| Classes and Objects | Student, Examination and ExaminationHall |
| Encapsulation | Private fields with public accessors |
| Collections | ArrayList and Map |
| Arrays | Per-hall seat arrays |
| Enumeration | ExamSession and ExamStatus |
| Interface | SeatAllocationOperations |
| Exception Handling | CapacityExceededException |
| Multithreading | Thread-based allocation request |
| Synchronization | Synchronized allocation and attendance methods |
| Date Handling | LocalDate |

## 🛡️ Validation and Error Handling

The application includes basic checks for:

- Duplicate student USNs.
- Duplicate examination IDs.
- Duplicate room numbers.
- Invalid semester values.
- Invalid examination dates.
- Invalid menu input.
- Missing examination halls.
- Insufficient total seating capacity.
- Repeated allocation for the same examination.
- Attendance updates for students without an allocated seat.

## ⚠️ Current Limitations

This is an educational starter application. Keep these current behaviours in mind:

- Data is stored in memory and is lost when the application exits.
- Student and hall records do not yet have full update/delete workflows.
- The unallocated-student report is a placeholder for the current all-or-nothing allocation flow: if capacity is insufficient, allocation stops rather than partially assigning students.
- The current allocation uses semester matching; additional eligibility rules and timetable conflict checks can be added.
- The allocation request runs on a thread, and the allocation operation is synchronized. A full multi-user scheduling system would need broader concurrency and persistence design.

## 🔮 Future Enhancements

Ideas for extending the project:

- [ ] Save records using file handling or a database.
- [ ] Add student, exam and hall update/delete operations.
- [ ] Add a graphical user interface using Java Swing or JavaFX.
- [ ] Export hall tickets and reports as PDF.
- [ ] Add timetable and student exam-conflict validation.
- [ ] Support partial allocation and wait-list handling.
- [ ] Add configurable seating constraints, such as spacing between departments.
- [ ] Add administrator login and role-based access.
- [ ] Add automated unit tests.

---

<div align="center">

### Examination Hall & Seating Allocation System

**A practical Java project for smarter examination management.**

Made for learning, building and improving with Java.

</div>
