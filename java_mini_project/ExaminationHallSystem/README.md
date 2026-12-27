# Examination Hall and Seating Allocation System

Console-based Java project for student registration, exam management, hall management, seat allocation and reports.

## Requirements
- JDK 17 or later
- No external libraries

## Folder layout
- `Main.java` is in the project root.
- All supporting Java classes are inside `src/`.

## Compile and run
Open a terminal in this project folder and run:

```bash
javac -d out src/*.java Main.java
java -cp out Main
```

## Suggested test sequence
1. Register students for one semester.
2. Add an examination for that semester.
3. Add one or more halls.
4. Allocate seats.
5. Generate hall tickets and room-wise seating list.
6. Mark attendance and view the attendance sheet.
7. View hall utilization.

## Notes
- Student records are selected by matching the examination semester.
- Students are sorted by USN before allocation.
- An array is used for the seats in each hall.
- Allocation for the same examination cannot be repeated.
- Allocation is synchronized and invoked on a separate thread.
- Data is stored in memory and is cleared when the program exits. Persistent file/database storage can be added later.
- This is an educational starter project; full timetable-conflict checking and production-grade concurrent session management are not included.
