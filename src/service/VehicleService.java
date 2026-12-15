
package service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

import database.VehicleDAO;
import model.Vehicle;
import model.Customer;
import model.Car;
import model.Bike;
import model.ElectricVehicle;
import exception.DuplicateVehicleException;

public class VehicleService {

    private ArrayList<Vehicle> vehicles;
    private VehicleDAO vehicleDAO;

    public VehicleService() {
        vehicles = new ArrayList<Vehicle>();
        vehicleDAO = new VehicleDAO();
    }

    // ADD VEHICLE
    public void addVehicle(Customer customer, Scanner sc) {

        if (customer == null) {
            System.out.println("Please login before adding a vehicle.");
            return;
        }

        System.out.println("\n========== ADD VEHICLE ==========");

        System.out.print("Enter Vehicle Registration Number: ");
        String registrationNumber = sc.nextLine().trim();

        if (registrationNumber.isEmpty()) {
            System.out.println("Registration number cannot be empty.");
            return;
        }

        try {
            if (vehicleDAO.findByRegistration(registrationNumber) != null) {
                System.out.println("This vehicle is already registered!");
                return;
            }
        } catch (SQLException e) {
            System.out.println("Could not check vehicle: " + e.getMessage());
            return;
        }

        System.out.print("Enter Vehicle Brand: ");
        String brand = sc.nextLine().trim();

        System.out.print("Enter Vehicle Model: ");
        String model = sc.nextLine().trim();

        if (brand.isEmpty() || model.isEmpty()) {
            System.out.println("Brand and model cannot be empty.");
            return;
        }

        System.out.println("\nSelect Vehicle Type:");
        System.out.println("1. Car");
        System.out.println("2. Bike");
        System.out.println("3. Electric Vehicle");
        System.out.print("Enter choice: ");

        int choice;

        try {
            choice = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid vehicle type.");
            return;
        }

        int vehicleId = 1001;

        try {
            ArrayList<Vehicle> allVehicles = new ArrayList<>(
                    vehicleDAO.findAll()
            );

            for (Vehicle v : allVehicles) {
                if (v.getVehicleId() >= vehicleId) {
                    vehicleId = v.getVehicleId() + 1;
                }
            }

        } catch (SQLException e) {
            System.out.println("Could not generate vehicle ID: "
                    + e.getMessage());
            return;
        }

        String ownerId = customer.getUserId();
        Vehicle vehicle;

        try {

            switch (choice) {

                case 1:
                    System.out.print("Enter Number of Seats: ");
                    int seats = Integer.parseInt(sc.nextLine().trim());

                    vehicle = new Car(vehicleId, registrationNumber,
                            ownerId, brand, model, seats);
                    break;

                case 2:
                    System.out.print("Enter Engine Capacity (CC): ");
                    int engineCapacity =
                            Integer.parseInt(sc.nextLine().trim());

                    vehicle = new Bike(vehicleId, registrationNumber,
                            ownerId, brand, model, engineCapacity);
                    break;

                case 3:
                    System.out.print("Enter Battery Capacity (kWh): ");
                    double batteryCapacity =
                            Double.parseDouble(sc.nextLine().trim());

                    System.out.print("Enter Battery Percentage (0-100): ");
                    int batteryPercentage =
                            Integer.parseInt(sc.nextLine().trim());

                    vehicle = new ElectricVehicle(vehicleId,
                            registrationNumber, ownerId, brand, model,
                            batteryCapacity, batteryPercentage);
                    break;

                default:
                    System.out.println("Invalid vehicle type.");
                    return;
            }

            boolean saved = vehicleDAO.save(vehicle);

            if (saved) {
                vehicles.add(vehicle);
                System.out.println("\nVehicle saved successfully in MySQL!");
                vehicle.displayVehicleDetails();
            } else {
                System.out.println("Vehicle could not be saved.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid numeric details.");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid vehicle details: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Database error while saving vehicle: "
                    + e.getMessage());
        }
    }

    // CHECK DUPLICATE VEHICLE
    public void checkDuplicateVehicle(String registrationNumber)
            throws DuplicateVehicleException {

        try {
            if (vehicleDAO.findByRegistration(registrationNumber) != null) {
                throw new DuplicateVehicleException(
                        "This vehicle is already registered!"
                );
            }
        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Could not check vehicle database.", e
            );
        }
    }

    // VIEW CUSTOMER VEHICLES
    public void viewVehicles(Customer customer) {

        if (customer == null) {
            System.out.println("Customer information not found.");
            return;
        }

        System.out.println("\n========== MY VEHICLES ==========");

        try {
            ArrayList<Vehicle> customerVehicles =
                    new ArrayList<>(
                            vehicleDAO.findByOwnerId(customer.getUserId())
                    );

            if (customerVehicles.isEmpty()) {
                System.out.println("No vehicles registered yet.");
                return;
            }

            for (Vehicle vehicle : customerVehicles) {
                vehicle.displayVehicleDetails();
            }

        } catch (SQLException e) {
            System.out.println("Could not load vehicles: " + e.getMessage());
        }
    }

    // VIEW ALL REGISTERED VEHICLES
    public void viewAllVehicles() {

        System.out.println("\n========== ALL REGISTERED VEHICLES ==========");

        try {
            ArrayList<Vehicle> allVehicles =
                    new ArrayList<>(vehicleDAO.findAll());

            if (allVehicles.isEmpty()) {
                System.out.println("No vehicles registered.");
                return;
            }

            for (Vehicle vehicle : allVehicles) {
                vehicle.displayVehicleDetails();
            }

        } catch (SQLException e) {
            System.out.println("Could not load vehicles: " + e.getMessage());
        }
    }

    // GET ALL VEHICLES
    public ArrayList<Vehicle> getAllVehicles() {

        try {
            return new ArrayList<>(vehicleDAO.findAll());
        } catch (SQLException e) {
            System.out.println("Could not load vehicles: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
