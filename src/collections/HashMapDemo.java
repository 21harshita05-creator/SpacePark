package collections;
import java.util.HashMap;
public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<String, String> slots = new HashMap<>();
        slots.put("A1", "Car"); slots.put("A2", "Bike"); slots.put("B1", "EV");
        System.out.println("Slot details: " + slots);
        System.out.println("A1 is for: " + slots.get("A1"));
        slots.put("A2", "Car");
        System.out.println("Updated slots: " + slots);
        System.out.println("Contains B1? " + slots.containsKey("B1"));
    }
}