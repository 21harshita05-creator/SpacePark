package threading;
import java.util.concurrent.atomic.AtomicInteger;
public class AtomicityDemo {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger availableSlots = new AtomicInteger(10);
        Runnable booking = () -> {
            for (int i = 0; i < 3; i++) {
                int remaining = availableSlots.decrementAndGet();
                System.out.println(Thread.currentThread().getName() + " booked. Remaining: " + remaining);
            }
        };
        Thread t1 = new Thread(booking, "Customer-1");
        Thread t2 = new Thread(booking, "Customer-2");
        t1.start(); t2.start(); t1.join(); t2.join();
        System.out.println("Final available slots: " + availableSlots.get());
    }
}