package fundamentals;
public class EnumDemo {
    enum VehicleStatus { REGISTERED, PARKED, EXITED }
    public static void main(String[] args) {
        VehicleStatus status = VehicleStatus.REGISTERED;
        System.out.println("Current status: " + status);
        for (VehicleStatus value : VehicleStatus.values()) System.out.println(value);
    }
}