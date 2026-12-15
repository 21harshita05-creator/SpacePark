package testing;

import model.Car;
import model.Bike;
import model.ElectricVehicle;
import model.Vehicle;

public class VehicleTest {
    public static boolean testCarCreation() {
        Vehicle vehicle = new Car(1, "PB10AB1234", "U1001", "Honda", "City", 5);
        return vehicle instanceof Car && vehicle.getVehicleType().equals("Car");
    }

    public static boolean testBikeCreation() {
        Vehicle vehicle = new Bike(2, "PB10CD1234", "U1001", "Honda", "Activa", 110);
        return vehicle instanceof Bike && vehicle.getVehicleType().equals("Bike");
    }

    public static boolean testElectricVehicleCreation() {
        Vehicle vehicle = new ElectricVehicle(3, "PB10EF1234", "U1001",
                "Tata", "Nexon EV", 40.5, 90);
        return vehicle instanceof ElectricVehicle
                && vehicle.getVehicleType().equals("Electric Vehicle");
    }
}
