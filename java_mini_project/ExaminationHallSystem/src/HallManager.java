import java.util.*;

public class HallManager {
    private final List<ExaminationHall> halls = new ArrayList<>();
    public List<ExaminationHall> getHalls() { return halls; }
    public void addHall(Scanner sc) {
        System.out.print("Room number: "); String room = sc.nextLine().trim();
        for (ExaminationHall h : halls) if (h.getRoomNumber().equalsIgnoreCase(room)) {
            System.out.println("Room already exists."); return;
        }
        int capacity = StudentManager.readInt(sc, "Capacity: ");
        System.out.print("Facilities: "); String facilities = sc.nextLine().trim();
        if (room.isEmpty() || capacity <= 0) { System.out.println("Invalid hall details."); return; }
        halls.add(new ExaminationHall(room, capacity, facilities));
        System.out.println("Hall added.");
    }
    public void displayHalls() {
        if (halls.isEmpty()) { System.out.println("No halls added."); return; }
        System.out.printf("%-15s %-10s %s%n", "ROOM", "CAPACITY", "FACILITIES");
        for (ExaminationHall h : halls) h.displayHall();
    }
    public int getTotalCapacity() {
        int total = 0; for (ExaminationHall h : halls) total += h.getCapacity(); return total;
    }
}
