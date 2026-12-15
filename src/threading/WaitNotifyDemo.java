package threading;
public class WaitNotifyDemo {
    private static final Object lock = new Object();
    private static boolean slotReady = false;
    public static void main(String[] args) throws InterruptedException {
        Thread customer = new Thread(() -> {
            synchronized (lock) {
                while (!slotReady) {
                    try { System.out.println("Customer is waiting for a slot."); lock.wait(); }
                    catch (InterruptedException e) { Thread.currentThread().interrupt(); return; }
                }
                System.out.println("Customer received slot confirmation.");
            }
        });
        customer.start();
        Thread.sleep(300);
        synchronized (lock) { slotReady = true; lock.notifyAll(); }
        customer.join();
    }
}