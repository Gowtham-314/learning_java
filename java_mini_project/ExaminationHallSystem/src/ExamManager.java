import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;

public class ExamManager {
    private final List<Examination> exams = new ArrayList<>();
    public List<Examination> getExaminations() { return exams; }
    public Examination findById(int id) {
        for (Examination e : exams) if (e.getExamId() == id) return e;
        return null;
    }
    public void addExamination(Scanner sc) {
        int id = StudentManager.readInt(sc, "Exam ID: ");
        if (findById(id) != null) { System.out.println("Exam ID already exists."); return; }
        System.out.print("Subject: "); String subject = sc.nextLine().trim();
        System.out.print("Date (YYYY-MM-DD): "); String date = sc.nextLine().trim();
        System.out.println("1. MORNING  2. AFTERNOON  3. EVENING");
        int choice = StudentManager.readInt(sc, "Session: ");
        int sem = StudentManager.readInt(sc, "Semester (1-8): ");
        try {
            ExamSession session = choice == 1 ? ExamSession.MORNING :
                choice == 2 ? ExamSession.AFTERNOON : choice == 3 ? ExamSession.EVENING : null;
            if (subject.isEmpty() || session == null || sem < 1 || sem > 8) {
                System.out.println("Invalid examination details."); return;
            }
            exams.add(new Examination(id, subject, LocalDate.parse(date), session, sem));
            System.out.println("Examination added.");
        } catch (DateTimeParseException ex) { System.out.println("Use date format YYYY-MM-DD."); }
    }
    public void displayExaminations() {
        if (exams.isEmpty()) { System.out.println("No examinations added."); return; }
        System.out.printf("%-8s %-22s %-12s %-12s %-8s %-12s%n", "ID", "SUBJECT", "DATE", "SESSION", "SEM", "STATUS");
        for (Examination e : exams) e.displayExam();
    }
}
