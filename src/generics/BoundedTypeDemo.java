package generics;
public class BoundedTypeDemo {
    public static <T extends Number> double toDouble(T number) {
        return number.doubleValue();
    }
    public static void main(String[] args) {
        System.out.println(toDouble(100));
        System.out.println(toDouble(45.75));
    }
}