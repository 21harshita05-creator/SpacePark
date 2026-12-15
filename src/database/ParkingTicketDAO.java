
package database;

import model.ParkingTicket;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class ParkingTicketDAO {

    // Save a new parking ticket
    public boolean saveTicket(ParkingTicket ticket) {

        String sql = "INSERT INTO parking_tickets "
                + "(ticket_id, vehicle_number, slot_id, entry_time, "
                + "exit_time, parking_fee, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, ticket.getTicketId());
            ps.setString(2, ticket.getVehicleNumber());
            ps.setString(3, ticket.getSlotId());
            ps.setTimestamp(4,
                    Timestamp.valueOf(ticket.getEntryTime()));

            if (ticket.getExitTime() == null) {
                ps.setTimestamp(5, null);
            } else {
                ps.setTimestamp(5,
                        Timestamp.valueOf(ticket.getExitTime()));
            }

            ps.setDouble(6, ticket.getParkingFee());
            ps.setString(7, ticket.getStatus());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Ticket save failed: "
                    + e.getMessage());
            return false;
        }
    }

    // Find ticket using ticket ID
    public ParkingTicket getTicketById(String ticketId) {

        String sql = "SELECT * FROM parking_tickets "
                + "WHERE ticket_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, ticketId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    ParkingTicket ticket = new ParkingTicket(
                            rs.getString("ticket_id"),
                            rs.getString("vehicle_number"),
                            rs.getString("slot_id"),
                            rs.getTimestamp("entry_time")
                                    .toLocalDateTime()
                    );

                    Timestamp exitTimestamp =
                            rs.getTimestamp("exit_time");

                    LocalDateTime exitTime =
                            exitTimestamp == null ? null
                                    : exitTimestamp.toLocalDateTime();

                    ticket.setExitTime(exitTime);
                    ticket.setParkingFee(
                            rs.getDouble("parking_fee"));
                    ticket.setStatus(rs.getString("status"));

                    return ticket;
                }
            }

        } catch (SQLException e) {
            System.out.println("Ticket retrieval failed: "
                    + e.getMessage());
        }

        return null;
    }

    // Update ticket when vehicle exits
    public boolean updateTicket(ParkingTicket ticket) {

        String sql = "UPDATE parking_tickets SET "
                + "exit_time = ?, parking_fee = ?, status = ? "
                + "WHERE ticket_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (ticket.getExitTime() == null) {
                ps.setTimestamp(1, null);
            } else {
                ps.setTimestamp(1,
                        Timestamp.valueOf(ticket.getExitTime()));
            }

            ps.setDouble(2, ticket.getParkingFee());
            ps.setString(3, ticket.getStatus());
            ps.setString(4, ticket.getTicketId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Ticket update failed: "
                    + e.getMessage());
            return false;
        }
    }
}
