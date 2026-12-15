package threading;
public class DaemonThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread monitor = new Thread(() -> {
            while (true) {
                System.out.println("Background parking monitor is running.");
                try { Thread.sleep(200); } catch (InterruptedException e) { break; }
            }
        });
        monitor.setDaemon(true);
        monitor.start();
        Thread.sleep(450);
        System.out.println("Main task finished. JVM can stop daemon thread.");
    }
}