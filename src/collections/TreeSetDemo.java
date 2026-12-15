package collections;
import java.util.TreeSet;
public class TreeSetDemo {
    public static void main(String[] args) {
        TreeSet<String> slotIds = new TreeSet<>();
        slotIds.add("C3"); slotIds.add("A1"); slotIds.add("B2"); slotIds.add("A1");
        System.out.println("Unique sorted slot IDs: " + slotIds);
        System.out.println("Smallest ID: " + slotIds.first());
    }
}