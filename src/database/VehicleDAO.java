
package database;

import model.Vehicle;
import model.Car;
import model.Bike;
import model.ElectricVehicle;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleDAO {

    // Save vehicle
    public boolean save(Vehicle vehicle) throws SQLException {

        String sql = "INSERT INTO vehicles "
                + "(vehicle_id, registration_number, owner_id, brand, "
                + "model, vehicle_type, specification_one, specification_two) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vehicle.getVehicleId());
            ps.setString(2, vehicle.getRegistrationNumber());
            ps.setString(3, vehicle.getOwnerId());
            ps.setString(4, vehicle.getBrand());
            ps.setString(5, vehicle.getModel());
            ps.setString(6, vehicle.getVehicleType());

            if (vehicle instanceof Car) {
                Car car = (Car) vehicle;
                ps.setInt(7, car.getNumberOfSeats());
                ps.setNull(8, Types.INTEGER);

            } else if (vehicle instanceof Bike) {
                Bike bike = (Bike) vehicle;
                ps.setInt(7, bike.getEngineCapacity());
                ps.setNull(8, Types.INTEGER);

            } else if (vehicle instanceof ElectricVehicle) {
                ElectricVehicle ev = (ElectricVehicle) vehicle;
                ps.setDouble(7, ev.getBatteryCapacity());
                ps.setInt(8, ev.getBatteryPercentage());

            } else {
                ps.setNull(7, Types.DOUBLE);
                ps.setNull(8, Types.INTEGER);
            }

            return ps.executeUpdate() > 0;
        }
    }

    // Find vehicle by ID
    public Vehicle findById(int vehicleId) throws SQLException {

        String sql = "SELECT * FROM vehicles WHERE vehicle_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vehicleId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapVehicle(rs);
                }
            }
        }

        return null;
    }

    // Find vehicle by registration number
    public Vehicle findByRegistration(String registrationNumber)
            throws SQLException {

        String sql = "SELECT * FROM vehicles "
                + "WHERE registration_number = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, registrationNumber);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapVehicle(rs);
                }
            }
        }

        return null;
    }

    // Find all vehicles belonging to a customer
    public List<Vehicle> findByOwnerId(String ownerId)
            throws SQLException {

        List<Vehicle> vehicles = new ArrayList<>();

        String sql = "SELECT * FROM vehicles WHERE owner_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, ownerId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    vehicles.add(mapVehicle(rs));
                }
            }
        }

        return vehicles;
    }

    // Find all registered vehicles
    public List<Vehicle> findAll() throws SQLException {

        List<Vehicle> vehicles = new ArrayList<>();

        String sql = "SELECT * FROM vehicles";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                vehicles.add(mapVehicle(rs));
            }
        }

        return vehicles;
    }

    // Delete vehicle
    public boolean delete(int vehicleId) throws SQLException {

        String sql = "DELETE FROM vehicles WHERE vehicle_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vehicleId);

            return ps.executeUpdate() > 0;
        }
    }

    // Convert SQL record into Java Vehicle object
    private Vehicle mapVehicle(ResultSet rs) throws SQLException {

        int id = rs.getInt("vehicle_id");
        String registration = rs.getString("registration_number");
        String owner = rs.getString("owner_id");
        String brand = rs.getString("brand");
        String model = rs.getString("model");
        String type = rs.getString("vehicle_type");

        if ("Car".equalsIgnoreCase(type)) {

            return new Car(
                    id, registration, owner, brand, model,
                    rs.getInt("specification_one")
            );

        } else if ("Bike".equalsIgnoreCase(type)) {

            return new Bike(
                    id, registration, owner, brand, model,
                    rs.getInt("specification_one")
            );

        } else if ("Electric Vehicle".equalsIgnoreCase(type)
                || "ElectricVehicle".equalsIgnoreCase(type)) {

            return new ElectricVehicle(
                    id, registration, owner, brand, model,
                    rs.getDouble("specification_one"),
                    rs.getInt("specification_two")
            );
        }

        return new Vehicle(
                id, registration, owner, brand, model, type
        );
    }
}
