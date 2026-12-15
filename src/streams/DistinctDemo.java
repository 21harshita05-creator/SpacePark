
package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DistinctDemo {

    public static void main(String[] args) {

        List<String> vehicleTypes = Arrays.asList(
            "Car", "Bike", "Car", "Electric Car", "Bike"
        );

        List<String> uniqueTypes = vehicleTypes.stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Unique Vehicle Types:");

        System.out.println(uniqueTypes);
    }
}
