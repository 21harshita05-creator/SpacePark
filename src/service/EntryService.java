
package service;

import database.ParkingTicketDAO;
import exception.InvalidTicketException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import model.Booking;
import model.ParkingSlot;
import model.ParkingTicket;

public class EntryService {

    private static final List<ParkingTicket> activeTickets =
            new ArrayList<>();

    private static final Map<String, String> ticketVehicleTypes =
            new HashMap<>();

    private static final Map<String, Booking> ticketBookings =
            new HashMap<>();

    private static final ParkingTicketDAO ticketDAO =
            new ParkingTicketDAO();

    private final SlotAllocationService allocationService;
    private final BookingService bookingService;

    public EntryService() {

        allocationService =
                ParkingService.getSharedAllocationService();

        bookingService = new BookingService();
    }

    // Confirm vehicle entry and save ticket in MySQL
    public void recordEntry(Scanner sc) {

        System.out.println("\n------ CONFIRM VEHICLE ENTRY ------");

        System.out.print("Enter Booking ID: ");
        String bookingId = sc.nextLine().trim();

        if (bookingId.isEmpty()) {
            System.out.println("Booking ID cannot be empty.");
            return;
        }

        Booking booking = bookingService.getBooking(bookingId);

        if (booking == null) {
            System.out.println("Booking not found.");
            return;
        }

        if (!booking.getStatus().equalsIgnoreCase("ALLOCATED")) {
            System.out.println(
                    "Booking is not ready for entry. Current status: "
                    + booking.getStatus()
            );
            return;
        }

        String vehicleNumber = booking.getVehicleNumber();
        String vehicleType = booking.getVehicleType();
        String slotId = booking.getSlotId();

        // Check MySQL for an existing active ticket
        ParkingTicket existingTicket =
                ticketDAO.getActiveTicketByVehicleNumber(vehicleNumber);

        if (existingTicket != null) {
            System.out.println("This vehicle is already parked.");
            return;
        }

        try {

            ParkingSlot slot = allocationService.findSlot(slotId);

            if (slot == null || slot.isAvailable()
                    || slot.isUnderMaintenance()) {

                System.out.println(
                        "The booked slot is no longer reserved "
                        + "or is under maintenance."
                );
                return;
            }

            LocalDateTime entryTime = LocalDateTime.now();

            String ticketId = "SP" + System.currentTimeMillis();

            ParkingTicket ticket = new ParkingTicket(
                    ticketId,
                    vehicleNumber,
                    slotId,
                    entryTime
            );

            // IMPORTANT: Save ticket in MySQL
            boolean saved = ticketDAO.saveTicket(ticket);

            if (!saved) {
                System.out.println(
                        "Vehicle entry failed because ticket "
                        + "could not be saved in the database."
                );
                return;
            }

            // Keep in-memory information for existing methods
            activeTickets.add(ticket);
            ticketVehicleTypes.put(ticketId, vehicleType);
            ticketBookings.put(ticketId, booking);

            booking.setStatus("ACTIVE");

            System.out.println(
                    "\nVehicle entry confirmed successfully!"
            );

            System.out.println("Booking ID: " + bookingId);
            System.out.println("Vehicle Number: " + vehicleNumber);
            System.out.println("Vehicle Type: " + vehicleType);
            System.out.println("Allocated Slot: " + slotId);

            ticket.displayTicketDetails();

        } catch (Exception e) {

            System.out.println(
                    "Unable to confirm vehicle entry: "
                    + e.getMessage()
            );
        }
    }

    public static List<ParkingTicket> getActiveTickets() {
        return new ArrayList<>(activeTickets);
    }

    // Search active ticket in MySQL
    public static ParkingTicket findActiveTicket(String vehicleNumber)
            throws InvalidTicketException {

        if (vehicleNumber == null || vehicleNumber.trim().isEmpty()) {
            throw new InvalidTicketException(
                    "Vehicle number cannot be empty."
            );
        }

        ParkingTicket ticket =
                ticketDAO.getActiveTicketByVehicleNumber(vehicleNumber);

        if (ticket != null) {
            return ticket;
        }

        throw new InvalidTicketException(
                "No active parking ticket found."
        );
    }

    public static String getVehicleType(ParkingTicket ticket) {

        if (ticket == null) {
            return null;
        }

        String type = ticketVehicleTypes.get(ticket.getTicketId());

        if (type == null) {
            type = ticketDAO.getVehicleTypeByRegistrationNumber(
                    ticket.getVehicleNumber()
            );
        }

        return type;
    }

    public static void completeBooking(String ticketId) {

        Booking booking = ticketBookings.get(ticketId);

        if (booking != null) {
            booking.setStatus("COMPLETED");
        }
    }
}
