package collections;
import java.util.HashSet;
public class HashSetDemo {
    public static void main(String[] args) {
        HashSet<String> vehicleNumbers = new HashSet<>();
        vehicleNumbers.add("PB10AB1234");
        vehicleNumbers.add("PB10CD5678");
        vehicleNumbers.add("PB10AB1234");
        System.out.println("Unique registration numbers: " + vehicleNumbers);
    }
}