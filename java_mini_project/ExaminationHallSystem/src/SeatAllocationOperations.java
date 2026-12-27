import java.util.List;
public interface SeatAllocationOperations {
    void allocate(Examination exam, List<Student> students, List<ExaminationHall> halls)
        throws CapacityExceededException;
}
