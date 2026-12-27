import java.util.*;

public class ReportGenerator {
    private final SeatAllocation allocation;
    public ReportGenerator(SeatAllocation allocation) { this.allocation = allocation; }

    public void hallTickets(Examination exam) {
        List<SeatAssignment> list = allocation.getAllocations(exam.getExamId());
        if (list.isEmpty()) { System.out.println("No allocation found."); return; }
        for (SeatAssignment a : list) {
            System.out.println("\n--- STUDENT HALL TICKET ---");
            System.out.println("Name: " + a.getStudent().getName());
            System.out.println("USN: " + a.getStudent().getUsn());
            System.out.println("Subject: " + exam.getSubject());
            System.out.println("Date: " + exam.getDate() + " | Session: " + exam.getSession());
            System.out.println("Room: " + a.getRoomNumber() + " | Seat: " + a.getSeatNumber());
        }
    }
    public void seatingList(Examination exam) {
        List<SeatAssignment> list = allocation.getAllocations(exam.getExamId());
        if (list.isEmpty()) { System.out.println("No allocation found."); return; }
        String room = "";
        for (SeatAssignment a : list) {
            if (!room.equals(a.getRoomNumber())) {
                room = a.getRoomNumber();
                System.out.println("\nROOM " + room);
                System.out.printf("%-8s %-15s %-20s%n", "SEAT", "USN", "NAME");
            }
            System.out.printf("%-8d %-15s %-20s%n", a.getSeatNumber(),
                a.getStudent().getUsn(), a.getStudent().getName());
        }
    }
    public void attendanceSheet(Examination exam) {
        List<SeatAssignment> list = allocation.getAllocations(exam.getExamId());
        if (list.isEmpty()) { System.out.println("No allocation found."); return; }
        System.out.printf("%-15s %-20s %-10s%n", "USN", "NAME", "ATTENDANCE");
        for (SeatAssignment a : list) System.out.printf("%-15s %-20s %-10s%n",
            a.getStudent().getUsn(), a.getStudent().getName(), a.isPresent() ? "PRESENT" : "ABSENT");
    }
    public void utilization(Examination exam, List<ExaminationHall> halls) {
        List<SeatAssignment> list = allocation.getAllocations(exam.getExamId());
        if (list.isEmpty()) { System.out.println("No allocation found."); return; }
        System.out.printf("%-12s %-10s %-10s %-12s%n", "ROOM", "CAPACITY", "USED", "UTILIZATION");
        for (ExaminationHall h : halls) {
            int used = 0;
            for (SeatAssignment a : list) if (a.getRoomNumber().equals(h.getRoomNumber())) used++;
            System.out.printf("%-12s %-10d %-10d %.1f%%%n", h.getRoomNumber(),
                h.getCapacity(), used, used * 100.0 / h.getCapacity());
        }
    }
    public void unallocated(Examination exam) {
        List<Student> list = allocation.getUnallocated(exam.getExamId());
        if (list.isEmpty()) { System.out.println("No unallocated students recorded."); return; }
        for (Student s : list) s.displayStudent();
    }
}
