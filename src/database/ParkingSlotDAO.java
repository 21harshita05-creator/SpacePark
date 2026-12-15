
package database;

import model.ParkingSlot;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class ParkingSlotDAO {

    // CREATE: Save a parking slot
    public boolean save(ParkingSlot slot) throws SQLException {

        String sql = "INSERT INTO parking_slots "
                + "(slot_id, slot_type, available, under_maintenance) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, slot.getSlotId());
            ps.setString(2, slot.getSlotType());
            ps.setBoolean(3, slot.isAvailable());
            ps.setBoolean(4, slot.isUnderMaintenance());

            return ps.executeUpdate() > 0;
        }
    }

    // READ: Find slot by ID
    public ParkingSlot findById(String slotId)
            throws SQLException {

        String sql = "SELECT * FROM parking_slots WHERE slot_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, slotId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapSlot(rs);
                }
            }
        }

        return null;
    }

    // READ: Get all parking slots
    public List<ParkingSlot> findAll() throws SQLException {

        List<ParkingSlot> slots = new ArrayList<>();

        String sql = "SELECT * FROM parking_slots ORDER BY slot_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                slots.add(mapSlot(rs));
            }
        }

        return slots;
    }

    // UPDATE: Change availability
    public boolean updateAvailability(
            String slotId, boolean available)
            throws SQLException {

        String sql = "UPDATE parking_slots "
                + "SET available = ? "
                + "WHERE slot_id = ? AND under_maintenance = FALSE";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBoolean(1, available);
            ps.setString(2, slotId);

            return ps.executeUpdate() > 0;
        }
    }

    // UPDATE: Change maintenance status
    public boolean updateMaintenance(
            String slotId, boolean maintenance)
            throws SQLException {

        String sql = "UPDATE parking_slots "
                + "SET under_maintenance = ?, available = ? "
                + "WHERE slot_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBoolean(1, maintenance);
            ps.setBoolean(2, !maintenance);
            ps.setString(3, slotId);

            return ps.executeUpdate() > 0;
        }
    }

    // DELETE: Remove parking slot
    public boolean delete(String slotId) throws SQLException {

        String sql = "DELETE FROM parking_slots WHERE slot_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, slotId);

            return ps.executeUpdate() > 0;
        }
    }

    // Convert database record into ParkingSlot object
    private ParkingSlot mapSlot(ResultSet rs)
            throws SQLException {

        ParkingSlot slot = new ParkingSlot(
                rs.getString("slot_id"),
                rs.getString("slot_type")
        );

        boolean maintenance =
                rs.getBoolean("under_maintenance");

        boolean available = rs.getBoolean("available");

        slot.setUnderMaintenance(maintenance);

        if (!maintenance) {
            slot.setAvailable(available);
        }

        return slot;
    }
}
