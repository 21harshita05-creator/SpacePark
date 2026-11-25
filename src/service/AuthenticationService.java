
package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.Scanner;

import util.DBConnection;
import model.User;
import model.Customer;
import model.Admin;
import model.Operator;
import exception.InvalidUserException;

public class AuthenticationService {

    private ArrayList<User> users;

    public AuthenticationService() {

        users = new ArrayList<User>();

        createDefaultAccounts();
        loadUsers();
    }

    // Create default Admin and Operator accounts
    private void createDefaultAccounts() {

        String sql = "INSERT IGNORE INTO users "
                + "(user_id, name, email, password, phone_number, role, admin_role, shift) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Default Admin
            ps.setString(1, "A001");
            ps.setString(2, "Admin");
            ps.setString(3, "admin@spacepark.com");
            ps.setString(4, "admin123");
            ps.setString(5, "9876543210");
            ps.setString(6, "ADMIN");
            ps.setString(7, "Administrator");
            ps.setString(8, null);
            ps.executeUpdate();

            // Default Operator
            ps.setString(1, "O001");
            ps.setString(2, "Operator");
            ps.setString(3, "operator@spacepark.com");
            ps.setString(4, "operator123");
            ps.setString(5, "9876543211");
            ps.setString(6, "OPERATOR");
            ps.setString(7, null);
            ps.setString(8, "Morning");
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Default account setup failed: " + e.getMessage());
        }
    }

    // Load users from MySQL
    private void loadUsers() {

        users.clear();

        String sql = "SELECT * FROM users";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String role = rs.getString("role");

                User user;

                if ("ADMIN".equalsIgnoreCase(role)) {

                    user = new Admin(
                            rs.getString("user_id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("password"),
                            rs.getString("phone_number"),
                            rs.getString("admin_role")
                    );

                } else if ("OPERATOR".equalsIgnoreCase(role)) {

                    user = new Operator(
                            rs.getString("user_id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("password"),
                            rs.getString("phone_number"),
                            rs.getString("shift")
                    );

                } else {

                    user = new Customer(
                            rs.getString("user_id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("password"),
                            rs.getString("phone_number"),
                            rs.getString("membership_type")
                    );
                }

                users.add(user);
            }

        } catch (SQLException e) {
            System.out.println("Unable to load users: " + e.getMessage());
        }
    }

    // User Registration
    public void registerUser(Scanner sc) {

        System.out.println("\n----- USER REGISTRATION -----");

        System.out.print("Enter User ID: ");
        String userId = sc.nextLine().trim();

        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Email: ");
        String email = sc.nextLine().trim();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine().trim();

        if (userId.isEmpty() || name.isEmpty()
                || email.isEmpty() || password.trim().isEmpty()
                || phone.isEmpty()) {

            System.out.println("All fields are required!");
            return;
        }

        if (!email.contains("@") || !email.contains(".")) {
            System.out.println("Please enter a valid email address!");
            return;
        }

        String sql = "INSERT INTO users "
                + "(user_id, name, email, password, phone_number, role, membership_type) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, userId);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, password);
            ps.setString(5, phone);
            ps.setString(6, "CUSTOMER");
            ps.setString(7, "Regular");

            ps.executeUpdate();

            loadUsers();

            System.out.println("Registration Successful!");

        } catch (SQLIntegrityConstraintViolationException e) {

            System.out.println("User ID or Email already exists!");

        } catch (SQLException e) {

            System.out.println("Registration failed: " + e.getMessage());
        }
    }

    // User Login
    public User loginUser(Scanner sc) throws InvalidUserException {

        System.out.println("\n----- USER LOGIN -----");

        System.out.print("Enter Email: ");
        String email = sc.nextLine().trim();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        String sql = "SELECT * FROM users WHERE email = ? AND password = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    String role = rs.getString("role");
                    User user;

                    if ("ADMIN".equalsIgnoreCase(role)) {

                        user = new Admin(
                                rs.getString("user_id"),
                                rs.getString("name"),
                                rs.getString("email"),
                                rs.getString("password"),
                                rs.getString("phone_number"),
                                rs.getString("admin_role")
                        );

                    } else if ("OPERATOR".equalsIgnoreCase(role)) {

                        user = new Operator(
                                rs.getString("user_id"),
                                rs.getString("name"),
                                rs.getString("email"),
                                rs.getString("password"),
                                rs.getString("phone_number"),
                                rs.getString("shift")
                        );

                    } else {

                        user = new Customer(
                                rs.getString("user_id"),
                                rs.getString("name"),
                                rs.getString("email"),
                                rs.getString("password"),
                                rs.getString("phone_number"),
                                rs.getString("membership_type")
                        );
                    }

                    System.out.println("\nLogin Successful!");
                    System.out.println("Welcome, " + user.getName());

                    return user;
                }
            }

        } catch (SQLException e) {

            System.out.println("Login failed: " + e.getMessage());
            throw new InvalidUserException("Unable to connect to the database!");
        }

        throw new InvalidUserException("Invalid Email or Password!");
    }

    // Get All Users
    public ArrayList<User> getAllUsers() {

        loadUsers();

        return new ArrayList<User>(users);
    }
}
