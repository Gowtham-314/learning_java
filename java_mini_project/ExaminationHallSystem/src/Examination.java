import java.time.LocalDate;

public class Examination {
    private final int examId;
    private String subject;
    private LocalDate date;
    private ExamSession session;
    private int semester;
    private ExamStatus status = ExamStatus.UPCOMING;

    public Examination(int examId, String subject, LocalDate date, ExamSession session, int semester) {
        this.examId = examId; this.subject = subject; this.date = date;
        this.session = session; this.semester = semester;
    }
    public int getExamId() { return examId; }
    public String getSubject() { return subject; }
    public LocalDate getDate() { return date; }
    public ExamSession getSession() { return session; }
    public int getSemester() { return semester; }
    public ExamStatus getStatus() { return status; }
    public void setStatus(ExamStatus status) { this.status = status; }
    public void displayExam() {
        System.out.printf("%-8d %-22s %-12s %-12s %-8d %-12s%n",
            examId, subject, date, session, semester, status);
    }
}
