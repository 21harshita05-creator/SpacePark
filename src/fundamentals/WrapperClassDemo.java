package fundamentals;
public class WrapperClassDemo {
    public static void main(String[] args) {
        int vehicleId = 2001;
        Integer wrappedId = Integer.valueOf(vehicleId);
        int primitiveId = wrappedId.intValue();
        System.out.println("Wrapper object: " + wrappedId);
        System.out.println("Primitive value: " + primitiveId);
        System.out.println("Parsed value: " + Integer.parseInt("4001"));
    }
}