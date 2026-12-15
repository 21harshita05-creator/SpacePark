
package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CRUDDemo {

    public static void main(String[] args) {

        createUser();
        readUsers();
        updateUser();
        deleteUser();
    }

    // CREATE
    public static void createUser() {

        String sql = "INSERT INTO users "
                + "(user_id, name, email, password, phone_number, role) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "DEMO001");
            ps.setString(2, "Demo User");
            ps.setString(3, "demo@spacepark.com");
            ps.setString(4, "demo123");
            ps.setString(5, "9876543210");
            ps.setString(6, "CUSTOMER");

            ps.executeUpdate();
            System.out.println("User created successfully.");

        } catch (SQLException e) {
            System.out.println("Create failed: " + e.getMessage());
        }
    }

    // READ
    public static void readUsers() {

        String sql = "SELECT user_id, name, email, role FROM users";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                        rs.getString("user_id") + " | "
                        + rs.getString("name") + " | "
                        + rs.getString("email") + " | "
                        + rs.getString("role")
                );
            }

        } catch (SQLException e) {
            System.out.println("Read failed: " + e.getMessage());
        }
    }

    // UPDATE
    public static void updateUser() {

        String sql = "UPDATE users SET name = ? WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "Updated Demo User");
            ps.setString(2, "DEMO001");

            System.out.println(
                    "Updated rows: " + ps.executeUpdate()
            );

        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
        }
    }

    // DELETE
    public static void deleteUser() {

        String sql = "DELETE FROM users WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "DEMO001");

            System.out.println(
                    "Deleted rows: " + ps.executeUpdate()
            );

        } catch (SQLException e) {
            System.out.println("Delete failed: " + e.getMessage());
        }
    }
}
