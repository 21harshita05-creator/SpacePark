
package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortedDemo {

    public static void main(String[] args) {

        List<Double> parkingFees = Arrays.asList(
            120.0, 50.0, 200.0, 80.0
        );

        List<Double> sortedFees = parkingFees.stream()
                .sorted()
                .collect(Collectors.toList());

        System.out.println("Parking Fees in Ascending Order:");

        System.out.println(sortedFees);
    }
}
