
package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LimitSkipDemo {

    public static void main(String[] args) {

        List<String> bookings = Arrays.asList(
            "SP001", "SP002", "SP003", "SP004", "SP005"
        );

        List<String> firstThree = bookings.stream()
                .limit(3)
                .collect(Collectors.toList());

        List<String> afterFirstTwo = bookings.stream()
                .skip(2)
                .collect(Collectors.toList());

        System.out.println("First Three Bookings:");

        System.out.println(firstThree);

        System.out.println("\nAfter Skipping First Two:");

        System.out.println(afterFirstTwo);
    }
}
