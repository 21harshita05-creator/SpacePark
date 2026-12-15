package threading;
public class VisibilityDemo {
    private static volatile boolean parkingOpen = true;
    public static void main(String[] args) throws InterruptedException {
        Thread monitor = new Thread(() -> {
            while (parkingOpen) { }
            System.out.println("Monitor noticed that parking is closed.");
        });
        monitor.start();
        Thread.sleep(300);
        parkingOpen = false;
        monitor.join();
        System.out.println("Main thread closed parking.");
    }
}