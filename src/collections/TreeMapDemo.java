package collections;
import java.util.TreeMap;
public class TreeMapDemo {
    public static void main(String[] args) {
        TreeMap<String, String> slots = new TreeMap<>();
        slots.put("C3", "Available"); slots.put("A1", "Occupied"); slots.put("B2", "Available");
        System.out.println("Slots sorted by ID: " + slots);
        System.out.println("First slot: " + slots.firstKey());
        System.out.println("Last slot: " + slots.lastKey());
    }
}