
package database;

import model.Payment;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

public class PaymentDAO {

    // Save a payment in the database
    public boolean savePayment(Payment payment) {

        String sql = "INSERT INTO payments "
                + "(payment_id, ticket_id, amount, payment_method, "
                + "payment_status, payment_time) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, payment.getPaymentId());
            ps.setString(2, payment.getTicketId());
            ps.setDouble(3, payment.getAmount());
            ps.setString(4, payment.getPaymentMethod());
            ps.setString(5, payment.getPaymentStatus());
            ps.setTimestamp(6,
                    Timestamp.valueOf(payment.getPaymentTime()));

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Payment save failed: "
                    + e.getMessage());
            return false;
        }
    }

    // Find a payment using its ID
    public Payment getPaymentById(String paymentId) {

        String sql = "SELECT * FROM payments WHERE payment_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, paymentId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    Payment payment = new Payment(
                            rs.getString("payment_id"),
                            rs.getString("ticket_id"),
                            rs.getDouble("amount"),
                            rs.getString("payment_method")
                    );

                    payment.setPaymentStatus(
                            rs.getString("payment_status"));

                    return payment;
                }
            }

        } catch (SQLException e) {
            System.out.println("Payment retrieval failed: "
                    + e.getMessage());
        }

        return null;
    }

    // Update payment status
    public boolean updatePaymentStatus(
            String paymentId, String status) {

        String sql = "UPDATE payments SET payment_status = ? "
                + "WHERE payment_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setString(2, paymentId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Payment status update failed: "
                    + e.getMessage());
            return false;
        }
    }
}
