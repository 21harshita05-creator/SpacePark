
package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MapDemo {

    public static void main(String[] args) {

        List<String> vehicleTypes = Arrays.asList(
            "car", "bike", "electric car"
        );

        List<String> formattedTypes = vehicleTypes.stream()
                .map(type -> type.toUpperCase())
                .collect(Collectors.toList());

        System.out.println("Vehicle Types:");

        System.out.println(formattedTypes);
    }
}
