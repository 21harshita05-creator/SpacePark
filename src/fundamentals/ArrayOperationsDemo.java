package fundamentals;
import java.util.Arrays;
public class ArrayOperationsDemo {
    public static void main(String[] args) {
        int[] slotNumbers = {5, 2, 4, 1, 3};
        System.out.println("Before sorting: " + Arrays.toString(slotNumbers));
        Arrays.sort(slotNumbers);
        System.out.println("After sorting: " + Arrays.toString(slotNumbers));
    }
}