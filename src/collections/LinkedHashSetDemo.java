package collections;
import java.util.LinkedHashSet;
public class LinkedHashSetDemo {
    public static void main(String[] args) {
        LinkedHashSet<String> actions = new LinkedHashSet<>();
        actions.add("Registered");
        actions.add("Booked");
        actions.add("Parked");
        actions.add("Registered");
        System.out.println("Actions in insertion order: " + actions);
    }
}