
package streams;

@FunctionalInterface
interface ParkingCharge {
    double calculate(double hourlyRate, int hours);
}

public class FunctionalInterfaceDemo {

    public static void main(String[] args) {

        ParkingCharge charge = (rate, hours) -> rate * hours;

        double total = charge.calculate(30.0, 3);

        System.out.println("Parking Charge: Rs. " + total);
    }
}
