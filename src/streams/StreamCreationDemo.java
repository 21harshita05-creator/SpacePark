
package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamCreationDemo {

    public static void main(String[] args) {

        List<String> vehicles = Arrays.asList(
            "Car", "Bike", "Electric Car"
        );

        System.out.println("Stream from Collection:");

        vehicles.stream().forEach(System.out::println);

        System.out.println("\nStream using Stream.of():");

        Stream.of("P01", "P02", "P03")
              .forEach(System.out::println);

        System.out.println("\nStream from Array:");

        String[] slots = {"A01", "A02", "A03"};

        Arrays.stream(slots).forEach(System.out::println);
    }
}
