
package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import util.DBConnection;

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


    // Display bookings and parking tickets belonging to one customer.
    // Ownership is resolved through vehicles.owner_id.
    public void displayCustomerHistory(String customerId) {

        String sql =
                "SELECT record_type, record_id, vehicle_number, slot_id, "
              + "event_time, exit_time, record_status, parking_fee "
              + "FROM ( "
              + "    SELECT 'BOOKING' AS record_type, "
              + "           b.booking_id AS record_id, "
              + "           b.vehicle_number AS vehicle_number, "
              + "           b.slot_id AS slot_id, "
              + "           b.booking_time AS event_time, "
              + "           NULL AS exit_time, "
              + "           b.status AS record_status, "
              + "           NULL AS parking_fee "
              + "    FROM bookings b "
              + "    INNER JOIN vehicles v "
              + "      ON UPPER(v.registration_number) = UPPER(b.vehicle_number) "
              + "    WHERE v.owner_id = ? "
              + "    UNION ALL "
              + "    SELECT 'PARKING' AS record_type, "
              + "           t.ticket_id AS record_id, "
              + "           t.vehicle_number AS vehicle_number, "
              + "           t.slot_id AS slot_id, "
              + "           t.entry_time AS event_time, "
              + "           t.exit_time AS exit_time, "
              + "           t.status AS record_status, "
              + "           t.parking_fee AS parking_fee "
              + "    FROM parking_tickets t "
              + "    INNER JOIN vehicles v "
              + "      ON UPPER(v.registration_number) = UPPER(t.vehicle_number) "
              + "    WHERE v.owner_id = ? "
              + ") AS customer_history "
              + "ORDER BY event_time DESC";

        boolean found = false;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, customerId);
            ps.setString(2, customerId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    found = true;

                    System.out.println("\n----------------------------------------");
                    System.out.println("Record Type: " + rs.getString("record_type"));
                    System.out.println("Booking/Ticket ID: " + rs.getString("record_id"));
                    System.out.println("Vehicle Number: " + rs.getString("vehicle_number"));
                    System.out.println("Slot ID: " + rs.getString("slot_id"));
                    System.out.println("Date/Time: " + rs.getTimestamp("event_time"));

                    Timestamp exitTimestamp = rs.getTimestamp("exit_time");
                    System.out.println("Exit Time: "
                            + (exitTimestamp == null ? "Not exited yet" : exitTimestamp));

                    System.out.println("Status: " + rs.getString("record_status"));

                    Object fee = rs.getObject("parking_fee");
                    System.out.println("Parking Fee: "
                            + (fee == null ? "Not generated yet" : "Rs. " + fee));
                }
            }

        } catch (SQLException e) {
            System.out.println("Could not load parking history: " + e.getMessage());
            return;
        }

        if (!found) {
            System.out.println("No booking or parking records found for this customer.");
        } else {
            System.out.println("\nEnd of customer parking history.");
        }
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
