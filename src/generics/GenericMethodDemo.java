package generics;
public class GenericMethodDemo {
    public static <T> void display(T value) { System.out.println(value); }
    public static void main(String[] args) {
        display("SpacePark"); display(2001); display(45.5);
    }
}