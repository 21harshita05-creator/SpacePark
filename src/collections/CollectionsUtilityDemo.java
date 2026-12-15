package collections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class CollectionsUtilityDemo {
    public static void main(String[] args) {
        List<Integer> fees = new ArrayList<>();
        fees.add(100); fees.add(50); fees.add(150); fees.add(75);
        System.out.println("Original fees: " + fees);
        Collections.sort(fees);
        System.out.println("Sorted fees: " + fees);
        System.out.println("Maximum fee: " + Collections.max(fees));
        System.out.println("Minimum fee: " + Collections.min(fees));
        Collections.reverse(fees);
        System.out.println("Reversed fees: " + fees);
    }
}