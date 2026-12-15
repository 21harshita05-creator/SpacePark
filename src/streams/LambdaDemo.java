
package streams;

import java.util.Arrays;
import java.util.List;

public class LambdaDemo {

    public static void main(String[] args) {

        List<String> vehicles = Arrays.asList(
            "Car", "Bike", "Electric Car", "Electric Bike"
        );

        System.out.println("=== SPACEPARK VEHICLES ===");

        vehicles.forEach(vehicle -> System.out.println(vehicle));

        System.out.println("\nElectric Vehicles:");

        vehicles.forEach(vehicle -> {
            if (vehicle.contains("Electric")) {
                System.out.println(vehicle);
            }
        });
    }
}
