package collections;
import java.util.LinkedList;
public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> vehicles = new LinkedList<>();
        vehicles.add("Car"); vehicles.add("Bike"); vehicles.add("EV");
        vehicles.addFirst("Bus"); vehicles.addLast("Truck");
        System.out.println("Parking vehicle list: " + vehicles);
        System.out.println("First: " + vehicles.getFirst());
        vehicles.remove("Bike");
        System.out.println("After removal: " + vehicles);
    }
}