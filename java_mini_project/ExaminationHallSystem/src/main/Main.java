package main;

import java.util.Scanner;
import service.AllocationService;
import service.AttendanceManager;
import service.ExamManager;
import service.HallManager;
import service.HallTicketGenerator;
import service.ReportGenerator;
import service.StudentManager;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    private static final StudentManager studentManager = new StudentManager();
    private static final ExamManager examManager = new ExamManager();
    private static final HallManager hallManager = new HallManager();
    private static final AllocationService allocationService = new AllocationService();
    private static final HallTicketGenerator hallTicketGenerator = new HallTicketGenerator();
    private static final AttendanceManager attendanceManager = new AttendanceManager();
    private static final ReportGenerator reportGenerator = new ReportGenerator();

    public static void main(String[] args) {
        int choice;

        do {
            displayMenu();
            choice = readIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    registerStudent();
                    break;
                case 2:
                    viewStudentDetails();
                    break;
                case 3:
                    addExamination();
                    break;
                case 4:
                    viewExaminationDetails();
                    break;
                case 5:
                    addExaminationHall();
                    break;
                case 6:
                    viewHallDetails();
                    break;
                case 7:
                    allocateExaminationSeats();
                    break;
                case 8:
                    generateHallTickets();
                    break;
                case 9:
                    generateSeatingArrangement();
                    break;
                case 10:
                    generateAttendanceSheet();
                    break;
                case 11:
                    hallUtilizationReport();
                    break;
                case 12:
                    viewUnallocatedStudents();
                    break;
                case 13:
                    System.out.println("Exiting Examination Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please enter a number between 1 and 13.");
            }
            System.out.println();
        } while (choice != 13);

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("=========================================");
        System.out.println("      EXAMINATION MANAGEMENT SYSTEM      ");
        System.out.println("=========================================");
        System.out.println("Main Menu");
        System.out.println("1.  Register Student");
        System.out.println("2.  View Student Details");
        System.out.println("3.  Add Examination");
        System.out.println("4.  View Examination Details");
        System.out.println("5.  Add Examination Hall");
        System.out.println("6.  View Hall Details");
        System.out.println("7.  Allocate Examination Seats");
        System.out.println("8.  Generate Hall Tickets");
        System.out.println("9.  Generate Seating Arrangement");
        System.out.println("10. Generate Attendance Sheet");
        System.out.println("11. Hall Utilization Report");
        System.out.println("12. View Unallocated Students");
        System.out.println("13. Exit");
        System.out.println("=========================================");
    }

    static int readIntInput(String value) {
        while (true) 
        {
            System.out.print(value);
            if (!scanner.hasNextLine()) {
                return 13;
            }
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }

    private static void registerStudent() {
        System.out.println("--- Register Student ---");
        System.out.println("Student registration logic goes here.");
    }

    private static void viewStudentDetails() {
        System.out.println("--- View Student Details ---");
        System.out.println("Student details display logic goes here.");
    }

    private static void addExamination() {
        System.out.println("--- Add Examination ---");
        System.out.println("Add examination logic goes here.");
    }

    private static void viewExaminationDetails() {
        System.out.println("--- View Examination Details ---");
        System.out.println("Examination details display logic goes here.");
    }

    private static void addExaminationHall() {
        System.out.println("--- Add Examination Hall ---");
        System.out.println("Add hall logic goes here.");
    }

    private static void viewHallDetails() {
        System.out.println("--- View Hall Details ---");
        System.out.println("Hall details display logic goes here.");
    }

    private static void allocateExaminationSeats() {
        System.out.println("--- Allocate Examination Seats ---");
        System.out.println("Seat allocation logic goes here.");
    }

    private static void generateHallTickets() {
        System.out.println("--- Generate Hall Tickets ---");
        System.out.println("Hall ticket generation logic goes here.");
    }

    private static void generateSeatingArrangement() {
        System.out.println("--- Generate Seating Arrangement ---");
        System.out.println("Seating arrangement generation logic goes here.");
    }

    private static void generateAttendanceSheet() {
        System.out.println("--- Generate Attendance Sheet ---");
        System.out.println("Attendance sheet generation logic goes here.");
    }

    private static void hallUtilizationReport() {
        System.out.println("--- Hall Utilization Report ---");
        System.out.println("Hall utilization report logic goes here.");
    }

    private static void viewUnallocatedStudents() {
        System.out.println("--- View Unallocated Students ---");
        System.out.println("Unallocated students display logic goes here.");
    }
}
