package fundamentals;
public class StringHandlingDemo {
    public static void main(String[] args) {
        String registration = "pb10ab1234";
        System.out.println("Uppercase: " + registration.toUpperCase());
        System.out.println("Length: " + registration.length());
        System.out.println("Contains AB: " + registration.toUpperCase().contains("AB"));
    }
}