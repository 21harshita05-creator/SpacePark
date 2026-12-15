
package database;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Booking;
import util.DBConnection;

public class BookingDAO {

    // CREATE: Save booking
    public boolean save(Booking booking) throws SQLException {

        String sql = "INSERT INTO bookings "
                + "(booking_id, vehicle_number, vehicle_type, "
                + "slot_id, booking_time, status) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, booking.getBookingId());
            ps.setString(2, booking.getVehicleNumber());
            ps.setString(3, booking.getVehicleType());
            ps.setString(4, booking.getSlotId());
            ps.setTimestamp(5,
                    Timestamp.valueOf(booking.getBookingTime()));
            ps.setString(6, booking.getStatus());

            return ps.executeUpdate() > 0;
        }
    }

    // READ: Find booking by ID
    public Booking findById(String bookingId) throws SQLException {

        String sql = "SELECT * FROM bookings WHERE booking_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, bookingId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapBooking(rs);
                }
            }
        }

        return null;
    }

    // READ: Find bookings by vehicle number
    public List<Booking> findByVehicleNumber(String vehicleNumber)
            throws SQLException {

        List<Booking> bookings = new ArrayList<>();

        String sql = "SELECT * FROM bookings "
                + "WHERE UPPER(vehicle_number) = UPPER(?) "
                + "ORDER BY booking_time DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, vehicleNumber);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    bookings.add(mapBooking(rs));
                }
            }
        }

        return bookings;
    }

    // Find latest allocated booking for a vehicle
    public Booking findLatestAllocatedByVehicleNumber(
            String vehicleNumber) throws SQLException {

        String sql = "SELECT * FROM bookings "
                + "WHERE UPPER(vehicle_number) = UPPER(?) "
                + "AND status = 'ALLOCATED' "
                + "ORDER BY booking_time DESC LIMIT 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, vehicleNumber);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapBooking(rs);
                }
            }
        }

        return null;
    }

    // Check whether the vehicle belongs to the logged-in customer
    public boolean isVehicleOwnedByCustomer(
            String vehicleNumber, String customerId) throws SQLException {

        String sql = "SELECT COUNT(*) FROM vehicles "
                + "WHERE UPPER(registration_number) = UPPER(?) "
                + "AND owner_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, vehicleNumber);
            ps.setString(2, customerId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }

        return false;
    }

    // READ: Get all bookings
    public List<Booking> findAll() throws SQLException {

        List<Booking> bookings = new ArrayList<>();

        String sql = "SELECT * FROM bookings ORDER BY booking_time DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                bookings.add(mapBooking(rs));
            }
        }

        return bookings;
    }

    // UPDATE: Update booking status
    public boolean updateStatus(String bookingId, String status)
            throws SQLException {

        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Booking status cannot be empty.");
        }

        String sql = "UPDATE bookings SET status = ? "
                + "WHERE booking_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status.trim());
            ps.setString(2, bookingId);

            return ps.executeUpdate() > 0;
        }
    }

    // DELETE: Delete booking
    public boolean delete(String bookingId) throws SQLException {

        String sql = "DELETE FROM bookings WHERE booking_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, bookingId);

            return ps.executeUpdate() > 0;
        }
    }

    // Convert database record into Booking object
    private Booking mapBooking(ResultSet rs) throws SQLException {

        Booking booking = new Booking(
                rs.getString("booking_id"),
                rs.getString("vehicle_number"),
                rs.getString("vehicle_type")
        );

        booking.setSlotId(rs.getString("slot_id"));
        booking.setStatus(rs.getString("status"));

        Timestamp timestamp = rs.getTimestamp("booking_time");

        if (timestamp != null) {
            booking.setBookingTime(timestamp.toLocalDateTime());
        }

        return booking;
    }
}
