
package database;

import model.Customer;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

    // Add a new customer to database
    public boolean save(Customer customer) throws SQLException {

        String sql = "INSERT INTO users "
                + "(user_id, name, email, password, phone_number, role, membership_type) "
                + "VALUES (?, ?, ?, ?, ?, 'CUSTOMER', ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, customer.getUserId());
            ps.setString(2, customer.getName());
            ps.setString(3, customer.getEmail());
            ps.setString(4, customer.getPassword());
            ps.setString(5, customer.getPhoneNumber());
            ps.setString(6, customer.getMembershipType());

            return ps.executeUpdate() > 0;
        }
    }

    // Find customer using ID
    public Customer findById(String userId) throws SQLException {

        String sql = "SELECT * FROM users "
                + "WHERE user_id = ? AND role = 'CUSTOMER'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapCustomer(rs);
                }
            }
        }

        return null;
    }

    // Find customer using email
    public Customer findByEmail(String email) throws SQLException {

        String sql = "SELECT * FROM users "
                + "WHERE email = ? AND role = 'CUSTOMER'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapCustomer(rs);
                }
            }
        }

        return null;
    }

    // Get all customers
    public List<Customer> findAll() throws SQLException {

        List<Customer> customers = new ArrayList<>();

        String sql = "SELECT * FROM users WHERE role = 'CUSTOMER'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                customers.add(mapCustomer(rs));
            }
        }

        return customers;
    }

    // Update customer membership
    public boolean updateMembership(
            String userId, String membershipType)
            throws SQLException {

        String sql = "UPDATE users "
                + "SET membership_type = ? "
                + "WHERE user_id = ? AND role = 'CUSTOMER'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, membershipType);
            ps.setString(2, userId);

            return ps.executeUpdate() > 0;
        }
    }

    // Delete customer
    public boolean delete(String userId) throws SQLException {

        String sql = "DELETE FROM users "
                + "WHERE user_id = ? AND role = 'CUSTOMER'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, userId);

            return ps.executeUpdate() > 0;
        }
    }

    // Convert database record into Customer object
    private Customer mapCustomer(ResultSet rs)
            throws SQLException {

        return new Customer(
                rs.getString("user_id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("password"),
                rs.getString("phone_number"),
                rs.getString("membership_type")
        );
    }
}
