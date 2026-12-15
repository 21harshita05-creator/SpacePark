package threading;
public class ThreadPriorityDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread low = new Thread(() -> System.out.println("Low priority task"));
        Thread high = new Thread(() -> System.out.println("High priority task"));
        low.setPriority(Thread.MIN_PRIORITY);
        high.setPriority(Thread.MAX_PRIORITY);
        low.start(); high.start();
        low.join(); high.join();
        System.out.println("Priority can influence scheduling, but order is not guaranteed.");
    }
}