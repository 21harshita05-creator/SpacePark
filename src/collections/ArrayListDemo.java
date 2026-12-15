package collections;
import java.util.ArrayList;
public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> registeredVehicles = new ArrayList<>();
        registeredVehicles.add("PB10AB1234");
        registeredVehicles.add("PB10CD5678");
        registeredVehicles.add("PB10EF9012");
        System.out.println("Vehicles: " + registeredVehicles);
        registeredVehicles.remove("PB10CD5678");
        System.out.println("After removal: " + registeredVehicles);
    }
}