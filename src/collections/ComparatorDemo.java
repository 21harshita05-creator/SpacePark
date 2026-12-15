package collections;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import model.ParkingSlot;
public class ComparatorDemo {
    public static void main(String[] args) {
        List<ParkingSlot> slots = new ArrayList<>();
        slots.add(new ParkingSlot("A3", "EV"));
        slots.add(new ParkingSlot("A1", "Car"));
        slots.add(new ParkingSlot("A2", "Bike"));
        slots.sort(Comparator.comparing(ParkingSlot::getSlotType));
        System.out.println("Slots sorted by vehicle type using Comparator:");
        for (ParkingSlot slot : slots) System.out.println(slot);
    }
}