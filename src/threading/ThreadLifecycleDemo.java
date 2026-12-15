package threading;
public class ThreadLifecycleDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> {
            try { Thread.sleep(300); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        System.out.println("New: " + t.getState());
        t.start();
        System.out.println("After start: " + t.getState());
        Thread.sleep(50);
        System.out.println("During sleep: " + t.getState());
        t.join();
        System.out.println("After completion: " + t.getState());
    }
}