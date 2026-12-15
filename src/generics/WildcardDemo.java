package generics;
import java.util.Arrays;
import java.util.List;
public class WildcardDemo {
    public static void printList(List<?> values) {
        for (Object value : values) System.out.println(value);
    }
    public static void main(String[] args) {
        printList(Arrays.asList("Car", "Bike"));
        printList(Arrays.asList(1, 2, 3));
    }
}