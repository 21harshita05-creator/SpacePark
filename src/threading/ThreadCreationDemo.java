package threading;
public class ThreadCreationDemo {
    public static void main(String[] args) {
        Thread t = new Thread(() -> System.out.println("Parking status checked by a new thread."));
        t.start();
        System.out.println("Main thread is running.");
    }
}