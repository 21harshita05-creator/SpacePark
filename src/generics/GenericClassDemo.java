package generics;
public class GenericClassDemo<T> {
    private T data;
    public GenericClassDemo(T data) { this.data = data; }
    public T getData() { return data; }
    public static void main(String[] args) {
        GenericClassDemo<String> ticket = new GenericClassDemo<>("TICKET-4001");
        System.out.println(ticket.getData());
    }
}