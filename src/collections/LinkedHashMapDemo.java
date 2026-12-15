package collections;
import java.util.LinkedHashMap;
public class LinkedHashMapDemo {
    public static void main(String[] args) {
        LinkedHashMap<String, String> bookings = new LinkedHashMap<>();
        bookings.put("B101", "MH12AB1234");
        bookings.put("B102", "PB10CD5678");
        bookings.put("B103", "RJ14EF9012");
        System.out.println("Bookings in insertion order:");
        for (String id : bookings.keySet()) System.out.println(id + " -> " + bookings.get(id));
    }
}