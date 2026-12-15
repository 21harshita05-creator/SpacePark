
package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FilterDemo {

    public static void main(String[] args) {

        List<Integer> parkingHours = Arrays.asList(
            1, 3, 5, 2, 8, 4
        );

        List<Integer> longParkings = parkingHours.stream()
                .filter(hours -> hours >= 4)
                .collect(Collectors.toList());

        System.out.println("Parking of 4 hours or more:");

        System.out.println(longParkings);
    }
}
