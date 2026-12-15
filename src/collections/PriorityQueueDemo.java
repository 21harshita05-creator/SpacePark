package collections;
import java.util.PriorityQueue;
public class PriorityQueueDemo {
    public static void main(String[] args) {
        PriorityQueue<Integer> requests = new PriorityQueue<>();
        requests.offer(3); requests.offer(1); requests.offer(2);
        System.out.println("Next priority: " + requests.peek());
        while (!requests.isEmpty()) System.out.println("Processed: " + requests.poll());
    }
}