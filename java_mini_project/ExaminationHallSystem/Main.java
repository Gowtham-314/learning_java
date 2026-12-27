import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        StudentManager students = new StudentManager();
        ExamManager exams = new ExamManager();
        HallManager halls = new HallManager();
        SeatAllocation allocation = new SeatAllocation();
        ReportGenerator reports = new ReportGenerator(allocation);
        boolean running = true;

        while (running) {
            System.out.println("\n=== EXAMINATION HALL AND SEATING SYSTEM ===");
            System.out.println("1. Student Management");
            System.out.println("2. Examination Management");
            System.out.println("3. Hall Management");
            System.out.println("4. Allocate Seats");
            System.out.println("5. Generate Hall Tickets");
            System.out.println("6. Room-wise Seating List");
            System.out.println("7. Mark Attendance");
            System.out.println("8. Attendance Sheet");
            System.out.println("9. Hall Utilization Report");
            System.out.println("10. Unallocated Students");
            System.out.println("11. Exit");
            int choice = StudentManager.readInt(sc, "Enter choice: ");

            switch (choice) {
                case 1 -> studentMenu(students);
                case 2 -> examMenu(exams);
                case 3 -> hallMenu(halls);
                case 4 -> allocate(students, exams, halls, allocation);
                case 5 -> withExam(exams, e -> reports.hallTickets(e));
                case 6 -> withExam(exams, e -> reports.seatingList(e));
                case 7 -> markAttendance(exams, allocation);
                case 8 -> withExam(exams, e -> reports.attendanceSheet(e));
                case 9 -> {
                    Examination e = chooseExam(exams);
                    if (e != null) reports.utilization(e, halls.getHalls());
                }
                case 10 -> withExam(exams, e -> reports.unallocated(e));
                case 11 -> { running = false; System.out.println("Goodbye."); }
                default -> System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }

    private static void studentMenu(StudentManager m) {
        while (true) {
            System.out.println("\n-- STUDENT MANAGEMENT --\n1. Register\n2. Display\n3. Back");
            int c = StudentManager.readInt(sc, "Choice: ");
            if (c == 1) m.registerStudent(sc);
            else if (c == 2) m.displayStudents();
            else if (c == 3) return;
            else System.out.println("Invalid choice.");
        }
    }

    private static void examMenu(ExamManager m) {
        while (true) {
            System.out.println("\n-- EXAM MANAGEMENT --\n1. Add examination\n2. Display\n3. Back");
            int c = StudentManager.readInt(sc, "Choice: ");
            if (c == 1) m.addExamination(sc);
            else if (c == 2) m.displayExaminations();
            else if (c == 3) return;
            else System.out.println("Invalid choice.");
        }
    }

    private static void hallMenu(HallManager m) {
        while (true) {
            System.out.println("\n-- HALL MANAGEMENT --\n1. Add hall\n2. Display halls\n3. Total capacity\n4. Back");
            int c = StudentManager.readInt(sc, "Choice: ");
            if (c == 1) m.addHall(sc);
            else if (c == 2) m.displayHalls();
            else if (c == 3) System.out.println("Total capacity: " + m.getTotalCapacity());
            else if (c == 4) return;
            else System.out.println("Invalid choice.");
        }
    }

    private static void allocate(StudentManager sm, ExamManager em, HallManager hm, SeatAllocation sa) {
        Examination exam = chooseExam(em);
        if (exam == null) return;
        Thread request = new Thread(() -> {
            try { sa.allocate(exam, sm.getStudents(), hm.getHalls()); }
            catch (CapacityExceededException e) { System.out.println("CAPACITY ERROR: " + e.getMessage()); }
        });
        request.start();
        try { request.join(); }
        catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    private static void markAttendance(ExamManager em, SeatAllocation sa) {
        Examination exam = chooseExam(em);
        if (exam == null) return;
        System.out.print("Student USN: ");
        String usn = sc.nextLine().trim();
        System.out.print("Present? (Y/N): ");
        boolean present = sc.nextLine().trim().equalsIgnoreCase("Y");
        sa.markAttendance(exam.getExamId(), usn, present);
    }

    private interface ExamAction { void run(Examination exam); }

    private static void withExam(ExamManager em, ExamAction action) {
        Examination exam = chooseExam(em);
        if (exam != null) action.run(exam);
    }

    private static Examination chooseExam(ExamManager em) {
        if (em.getExaminations().isEmpty()) { System.out.println("Add an examination first."); return null; }
        em.displayExaminations();
        int id = StudentManager.readInt(sc, "Examination ID: ");
        Examination exam = em.findById(id);
        if (exam == null) System.out.println("Examination not found.");
        return exam;
    }
}
