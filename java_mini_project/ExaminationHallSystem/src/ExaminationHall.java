public class ExaminationHall {
    private final String roomNumber;
    private int capacity;
    private String facilities;

    public ExaminationHall(String roomNumber, int capacity, String facilities) {
        this.roomNumber = roomNumber.trim().toUpperCase();
        this.capacity = capacity; this.facilities = facilities;
    }
    public String getRoomNumber() { return roomNumber; }
    public int getCapacity() { return capacity; }
    public String getFacilities() { return facilities; }
    public void displayHall() {
        System.out.printf("%-15s %-10d %s%n", roomNumber, capacity, facilities);
    }
}
