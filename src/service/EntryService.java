
package service;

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

    private static int ticketCounter = 1001;

    private final SlotAllocationService allocationService;
    private final BookingService bookingService;

    public EntryService() {
        allocationService =
                ParkingService.getSharedAllocationService();

        bookingService = new BookingService();
    }

    // OPERATOR CONFIRMS CUSTOMER BOOKING AND RECORDS ENTRY
    public void recordEntry(Scanner sc) {

        System.out.println("\n------ CONFIRM VEHICLE ENTRY ------");

        System.out.print("Enter Booking ID: ");
        String bookingId = sc.nextLine().trim();

        if (bookingId.isEmpty()) {
            System.out.println("Booking ID cannot be empty.");
            return;
        }

        // Find customer's booking
        Booking booking = bookingService.getBooking(bookingId);

        if (booking == null) {
            System.out.println("Booking not found.");
            return;
        }

        // Only allocated bookings can enter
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

        // Prevent duplicate active tickets
        for (ParkingTicket ticket : activeTickets) {

            if (ticket.getVehicleNumber().equalsIgnoreCase(vehicleNumber)
                    && ticket.getStatus().equalsIgnoreCase("ACTIVE")) {

                System.out.println(
                        "This vehicle is already parked."
                );
                return;
            }
        }

        try {

            // Verify the slot reserved by the booking
            ParkingSlot slot =
                    allocationService.findSlot(slotId);

            if (slot.isAvailable() || slot.isUnderMaintenance()) {
                System.out.println(
                        "The booked slot is no longer reserved or is under maintenance."
                );
                return;
            }

            // IMPORTANT: Actual parking timer starts NOW
            LocalDateTime entryTime = LocalDateTime.now();

            String ticketId = "SP" + ticketCounter++;

            ParkingTicket ticket = new ParkingTicket(
                    ticketId,
                    vehicleNumber,
                    slotId,
                    entryTime
            );

            // Save ticket and related information in memory
            activeTickets.add(ticket);
            ticketVehicleTypes.put(ticketId, vehicleType);
            ticketBookings.put(ticketId, booking);

            // Update booking status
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

    // GET ALL PARKING TICKETS
    public static List<ParkingTicket> getActiveTickets() {

        return new ArrayList<>(activeTickets);
    }

    // FIND ACTIVE TICKET
    public static ParkingTicket findActiveTicket(String vehicleNumber)
            throws InvalidTicketException {

        if (vehicleNumber == null || vehicleNumber.trim().isEmpty()) {

            throw new InvalidTicketException(
                    "Vehicle number cannot be empty."
            );
        }

        for (ParkingTicket ticket : activeTickets) {

            if (ticket.getVehicleNumber().equalsIgnoreCase(
                    vehicleNumber.trim())
                    && ticket.getStatus().equalsIgnoreCase("ACTIVE")) {

                return ticket;
            }
        }

        throw new InvalidTicketException(
                "No active parking ticket found."
        );
    }

    // GET VEHICLE TYPE
    public static String getVehicleType(ParkingTicket ticket) {

        if (ticket == null) {
            return null;
        }

        return ticketVehicleTypes.get(ticket.getTicketId());
    }

    // COMPLETE THE RELATED BOOKING AFTER EXIT
    public static void completeBooking(String ticketId) {

        Booking booking = ticketBookings.get(ticketId);

        if (booking != null) {
            booking.setStatus("COMPLETED");
        }
    }
}
