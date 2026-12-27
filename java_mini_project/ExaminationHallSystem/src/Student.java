public class Student {
    private final String usn;
    private String name, department;
    private int semester;

    public Student(String usn, String name, String department, int semester) {
        this.usn = usn.trim().toUpperCase();
        this.name = name.trim();
        this.department = department.trim().toUpperCase();
        this.semester = semester;
    }
    public String getUsn() { return usn; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public int getSemester() { return semester; }
    public void setName(String name) { this.name = name.trim(); }
    public void setDepartment(String department) { this.department = department.trim().toUpperCase(); }
    public void setSemester(int semester) { this.semester = semester; }
    public void displayStudent() {
        System.out.printf("%-15s %-22s %-12s %-8d%n", usn, name, department, semester);
    }
}
