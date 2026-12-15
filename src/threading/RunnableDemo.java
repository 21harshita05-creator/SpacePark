package threading;
public class RunnableDemo {
    public static void main(String[] args) {
        Runnable task = () -> System.out.println("Runnable task: checking parking availability.");
        Thread t = new Thread(task);
        t.start();
    }
}