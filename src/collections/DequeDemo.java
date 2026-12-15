package collections;
import java.util.ArrayDeque;
import java.util.Deque;
public class DequeDemo {
    public static void main(String[] args) {
        Deque<String> recent = new ArrayDeque<>();
        recent.addFirst("Car"); recent.addLast("Bike"); recent.addLast("EV");
        System.out.println("Deque: " + recent);
        System.out.println("Removed from front: " + recent.removeFirst());
        System.out.println("Removed from rear: " + recent.removeLast());
        System.out.println("Remaining: " + recent);
    }
}