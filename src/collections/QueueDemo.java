package collections;
import java.util.LinkedList;
import java.util.Queue;
public class QueueDemo {
    public static void main(String[] args) {
        Queue<String> waiting = new LinkedList<>();
        waiting.offer("Booking-101"); waiting.offer("Booking-102"); waiting.offer("Booking-103");
        System.out.println("Waiting queue: " + waiting);
        System.out.println("Next: " + waiting.peek());
        System.out.println("Served: " + waiting.poll());
        System.out.println("Remaining: " + waiting);
    }
}