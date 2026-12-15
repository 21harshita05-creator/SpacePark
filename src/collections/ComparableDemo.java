package collections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.ParkingSlot;
public class ComparableDemo {
    public static void main(String[] args) {
        List<ParkingSlot> slots = new ArrayList<>();
        slots.add(new ParkingSlot("C3", "Car"));
        slots.add(new ParkingSlot("A1", "Bike"));
        slots.add(new ParkingSlot("B2", "EV"));
        Collections.sort(slots);
        System.out.println("Slots sorted by slot ID using Comparable:");
        for (ParkingSlot slot : slots) System.out.println(slot);
    }
}