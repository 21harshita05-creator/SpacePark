package main;

import java.util.Scanner;
import model.User;
import model.Customer;
import model.Admin;
import model.Operator;
import service.AuthenticationService;
import service.VehicleService;
import exception.InvalidUserException;

public class Menu {
    private final Scanner sc;
    private final AuthenticationService auth;
    private final VehicleService vehicleService;

    public Menu(Scanner sc, AuthenticationService auth, VehicleService vehicleService) {
        this.sc = sc;
        this.auth = auth;
        this.vehicleService = vehicleService;
    }

    public void showMainMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\\n========== SPACEPARK 2.0 ==========");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("0. Exit");
            int choice = readChoice();

            switch (choice) {
                case 1:
                    auth.registerUser(sc);
                    break;
                case 2:
                    login();
                    break;
                case 0:
                    running = false;
                    System.out.println("Thank you for using SpacePark!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void login() {
        try {
            User user = auth.loginUser(sc);
            if (user instanceof Customer) customerMenu((Customer) user);
            else if (user instanceof Admin) adminMenu((Admin) user);
            else if (user instanceof Operator) operatorMenu((Operator) user);
            else System.out.println("Unknown user role.");
        } catch (InvalidUserException e) {
            System.out.println(e.getMessage());
        }
    }

    private void customerMenu(Customer customer) {
        boolean active = true;
        while (active) {
            System.out.println("\\n------ CUSTOMER MENU ------");
            System.out.println("1. View Profile");
            System.out.println("2. Add Vehicle");
            System.out.println("3. View My Vehicles");
            System.out.println("0. Logout");
            switch (readChoice()) {
                case 1: customer.displayUserDetails(); break;
                case 2: vehicleService.addVehicle(customer, sc); break;
                case 3: vehicleService.viewVehicles(customer); break;
                case 0: active = false; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private void adminMenu(Admin admin) {
        boolean active = true;
        while (active) {
            System.out.println("\\n------ ADMIN MENU ------");
            System.out.println("1. View Profile");
            System.out.println("2. View Registered Users");
            System.out.println("3. View All Vehicles");
            System.out.println("0. Logout");
            switch (readChoice()) {
                case 1: admin.displayUserDetails(); break;
                case 2:
                    for (User user : auth.getAllUsers()) user.displayUserDetails();
                    break;
                case 3: vehicleService.viewAllVehicles(); break;
                case 0: active = false; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private void operatorMenu(Operator operator) {
        boolean active = true;
        while (active) {
            System.out.println("\\n------ OPERATOR MENU ------");
            System.out.println("1. View Profile");
            System.out.println("0. Logout");
            switch (readChoice()) {
                case 1: operator.displayUserDetails(); break;
                case 0: active = false; break;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private int readChoice() {
        while (true) {
            System.out.print("Enter choice: ");
            String value = sc.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
}
