
package streams;

import java.util.Arrays;
import java.util.List;

public class MethodReferenceDemo {

    public static void main(String[] args) {

        List<String> vehicles = Arrays.asList(
            "Car", "Bike", "Electric Car"
        );

        System.out.println("Registered Vehicles:");

        vehicles.forEach(System.out::println);
    }
}
