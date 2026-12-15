
package database;

import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReportDAO {

    // Calculate total successful payment revenue
    public double getTotalRevenue() {

        String sql = "SELECT COALESCE(SUM(amount), 0) "
                + "FROM payments "
                + "WHERE LOWER(payment_status) = 'successful'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble(1);
            }

        } catch (SQLException e) {
            System.out.println("Revenue report failed: "
                    + e.getMessage());
        }

        return 0.0;
    }

    // Count currently active parking tickets
    public int getActiveTicketCount() {

        String sql = "SELECT COUNT(*) FROM parking_tickets "
                + "WHERE UPPER(status) = 'ACTIVE'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.out.println("Active ticket report failed: "
                    + e.getMessage());
        }

        return 0;
    }

    // Count completed parking tickets
    public int getCompletedTicketCount() {

        String sql = "SELECT COUNT(*) FROM parking_tickets "
                + "WHERE UPPER(status) = 'COMPLETED'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.out.println("Completed ticket report failed: "
                    + e.getMessage());
        }

        return 0;
    }

    // Display report
    public void displayReport() {

        System.out.println("\n====== PARKING REPORT ======");
        System.out.println("Total Revenue: Rs. "
                + getTotalRevenue());
        System.out.println("Active Tickets: "
                + getActiveTicketCount());
        System.out.println("Completed Tickets: "
                + getCompletedTicketCount());
    }
}
