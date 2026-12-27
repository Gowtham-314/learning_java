import java.util.*;

public class StudentManager {
    private final List<Student> students = new ArrayList<>();
    public List<Student> getStudents() { return students; }
    public Student findByUsn(String usn) {
        for (Student s : students) if (s.getUsn().equalsIgnoreCase(usn.trim())) return s;
        return null;
    }
    public void registerStudent(Scanner sc) {
        System.out.print("USN: "); String usn = sc.nextLine().trim();
        if (usn.isEmpty() || findByUsn(usn) != null) { System.out.println("Invalid or duplicate USN."); return; }
        System.out.print("Name: "); String name = sc.nextLine().trim();
        System.out.print("Department: "); String dept = sc.nextLine().trim();
        int sem = readInt(sc, "Semester (1-8): ");
        if (name.isEmpty() || dept.isEmpty() || sem < 1 || sem > 8) { System.out.println("Invalid details."); return; }
        students.add(new Student(usn, name, dept, sem));
        System.out.println("Student registered.");
    }
    public void displayStudents() {
        if (students.isEmpty()) { System.out.println("No students registered."); return; }
        System.out.printf("%-15s %-22s %-12s %-8s%n", "USN", "NAME", "DEPARTMENT", "SEMESTER");
        for (Student s : students) s.displayStudent();
    }
    public static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a valid number."); }
        }
    }
}
