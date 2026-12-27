public class SeatAssignment {
    private final int examId, seatNumber;
    private final String roomNumber;
    private final Student student;
    private boolean present;

    public SeatAssignment(int examId, String roomNumber, int seatNumber, Student student) {
        this.examId = examId; this.roomNumber = roomNumber;
        this.seatNumber = seatNumber; this.student = student;
    }
    public int getExamId() { return examId; }
    public String getRoomNumber() { return roomNumber; }
    public int getSeatNumber() { return seatNumber; }
    public Student getStudent() { return student; }
    public boolean isPresent() { return present; }
    public void setPresent(boolean present) { this.present = present; }
}
