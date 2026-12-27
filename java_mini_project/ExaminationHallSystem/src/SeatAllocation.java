import java.util.*;

public class SeatAllocation implements SeatAllocationOperations {
    private final Map<Integer, List<SeatAssignment>> allocations = new HashMap<>();
    private final Map<Integer, List<Student>> unallocated = new HashMap<>();

    @Override
    public synchronized void allocate(Examination exam, List<Student> allStudents,
                                       List<ExaminationHall> halls) throws CapacityExceededException {
        if (allocations.containsKey(exam.getExamId())) {
            System.out.println("Allocation already exists for this exam."); return;
        }
        if (halls.isEmpty()) throw new CapacityExceededException("No halls available.");
        List<Student> eligible = new ArrayList<>();
        for (Student s : allStudents) if (s.getSemester() == exam.getSemester()) eligible.add(s);
        eligible.sort(Comparator.comparing(Student::getUsn));
        int capacity = 0; for (ExaminationHall h : halls) capacity += h.getCapacity();
        if (eligible.isEmpty()) { System.out.println("No students for this semester."); return; }
        if (capacity < eligible.size()) throw new CapacityExceededException(
            "Registered students: " + eligible.size() + ", available seats: " + capacity);
        List<SeatAssignment> result = new ArrayList<>();
        int index = 0;
        for (ExaminationHall hall : halls) {
            Student[] seats = new Student[hall.getCapacity()];
            for (int i = 0; i < seats.length && index < eligible.size(); i++) {
                Student s = eligible.get(index++);
                seats[i] = s;
                result.add(new SeatAssignment(exam.getExamId(), hall.getRoomNumber(), i + 1, s));
            }
        }
        allocations.put(exam.getExamId(), result);
        unallocated.put(exam.getExamId(), new ArrayList<>());
        System.out.println("Allocated seats for " + result.size() + " students.");
    }
    public synchronized List<SeatAssignment> getAllocations(int id) {
        return allocations.getOrDefault(id, Collections.emptyList());
    }
    public synchronized List<Student> getUnallocated(int id) {
        return unallocated.getOrDefault(id, Collections.emptyList());
    }
    public synchronized void markAttendance(int id, String usn, boolean present) {
        for (SeatAssignment a : getAllocations(id)) if (a.getStudent().getUsn().equalsIgnoreCase(usn)) {
            a.setPresent(present); System.out.println("Attendance updated."); return;
        }
        System.out.println("No allocated student found for that USN.");
    }
}
