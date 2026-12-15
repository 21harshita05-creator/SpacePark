package threading;
public class SleepJoinInterruptDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            try {
                System.out.println("Worker started.");
                Thread.sleep(5000);
                System.out.println("Worker completed.");
            } catch (InterruptedException e) {
                System.out.println("Worker was interrupted.");
                Thread.currentThread().interrupt();
            }
        });
        worker.start();
        Thread.sleep(300);
        worker.interrupt();
        worker.join();
        System.out.println("Main thread continues after join.");
    }
}