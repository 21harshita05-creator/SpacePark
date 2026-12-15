
package service;

import database.BookingDAO;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import model.Booking;
import model.Customer;
import model.ParkingSlot;

public class BookingService {

    private static final Map<String, Booking> SHARED_BOOKINGS =
            new LinkedHashMap<>();

    private final SlotAllocationService allocationService;
    private final QueueManager queueManager;
    private final Map<String, Booking> bookings;
    private final BookingDAO bookingDAO;

    // Default constructor used by Main.java and ParkingService
    public BookingService() {
        this(
            ParkingService.getSharedAllocationService(),
            ParkingService.getSharedQueueManager(),
            SHARED_BOOKINGS
        );
    }

    // Constructor for independent testing
    public BookingService(
            SlotAllocationService allocationService,
            QueueManager queueManager) {

        this(
            allocationService,
            queueManager,
            new LinkedHashMap<>()
        );
    }

    // Internal constructor
    private BookingService(
            SlotAllocationService allocationService,
            QueueManager queueManager,
            Map<String, Booking> bookings) {

        if (allocationService == null || queueManager == null) {
            throw new IllegalArgumentException(
                    "Services cannot be null.");
        }

        this.allocationService = allocationService;
        this.queueManager = queueManager;
        this.bookings = bookings;
        this.bookingDAO = new BookingDAO();

        // Load previously saved bookings from MySQL
        loadBookingsFromDatabase();
    }

    // LOAD BOOKINGS FROM DATABASE
    private synchronized void loadBookingsFromDatabase() {

        try {
            List<Booking> savedBookings = bookingDAO.findAll();

            for (Booking booking : savedBookings) {

                String normalizedId =
                        booking.getBookingId().trim().toUpperCase();

                bookings.put(normalizedId, booking);
            }

        } catch (SQLException e) {

            System.out.println(
                    "Could not load bookings from database: "
                    + e.getMessage());
        }
    }

    // CREATE BOOKING THROUGH CUSTOMER MENU
    public Booking createBooking(Customer customer, Scanner sc) {

        if (customer == null) {
            System.out.println(
                    "Please login before booking a slot.");
            return null;
        }

        System.out.println("===== PARKING BOOKING =====");

        System.out.print("Enter Booking ID: ");
        String bookingId = sc.nextLine().trim();

        System.out.print("Enter Vehicle Number: ");
        String vehicleNumber = sc.nextLine().trim();

        System.out.print("Enter Vehicle Type (Car/Bike/EV): ");
        String vehicleType = sc.nextLine().trim();

        try {

            return createBooking(
                    bookingId,
                    vehicleNumber,
                    vehicleType
            );

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
            return null;

        } catch (IllegalStateException e) {

            System.out.println(e.getMessage());
            return null;
        }
    }

    // CREATE BOOKING
    public synchronized Booking createBooking(
            String bookingId,
            String vehicleNumber,
            String vehicleType) {

        if (bookingId == null || bookingId.trim().isEmpty()
                || vehicleNumber == null
                || vehicleNumber.trim().isEmpty()
                || vehicleType == null
                || vehicleType.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Booking details cannot be empty.");
        }

        bookingId = bookingId.trim();
        vehicleNumber = vehicleNumber.trim();
        vehicleType = vehicleType.trim();

        String normalizedBookingId =
                bookingId.toUpperCase();

        // Check duplicate in memory
        if (bookings.containsKey(normalizedBookingId)) {

            throw new IllegalArgumentException(
                    "Booking ID already exists: " + bookingId);
        }

        try {

            // Check duplicate in MySQL
            if (bookingDAO.findById(bookingId) != null) {

                throw new IllegalArgumentException(
                        "Booking ID already exists: " + bookingId);
            }

            // Create booking object
            Booking booking = new Booking(
                    bookingId,
                    vehicleNumber,
                    vehicleType
            );

            // Allocate parking slot
            ParkingSlot slot =
                    allocationService.allocateSlot(vehicleType);

            boolean waiting = false;

            if (slot != null) {

                booking.setSlotId(slot.getSlotId());
                booking.setStatus("ALLOCATED");

                System.out.println(
                        "Slot allocated successfully: "
                        + slot.getSlotId());

            } else {

                booking.setStatus("WAITING");
                waiting = true;

                System.out.println(
                        "No matching slot available. "
                        + "Booking will be added to waiting queue.");
            }

            // Save booking in MySQL
            boolean saved = bookingDAO.save(booking);

            if (!saved) {

                throw new IllegalStateException(
                        "Booking could not be saved in database.");
            }

            // Add to memory only after successful database save
            bookings.put(normalizedBookingId, booking);

            // Add waiting booking to queue after successful save
            if (waiting) {
                queueManager.addToQueue(booking);
            }

            System.out.println(
                    "Booking saved successfully in database!");

            return booking;

        } catch (SQLException e) {

            System.out.println(
                    "Database error: " + e.getMessage());

            throw new IllegalStateException(
                    "Unable to create booking.", e);
        }
    }

    // GET BOOKING
    public synchronized Booking getBooking(String bookingId) {

        if (bookingId == null) {
            return null;
        }

        return bookings.get(
                bookingId.trim().toUpperCase()
        );
    }

    // PROCESS WAITING QUEUE
    public synchronized void processWaitingQueue() {

        while (queueManager.getQueueSize() > 0) {

            Booking allocated =
                    queueManager.processNextRequest(
                            allocationService
                    );

            if (allocated == null) {
                break;
            }

            try {

                // Update booking status in database
                boolean updated = bookingDAO.updateStatus(
                        allocated.getBookingId(),
                        "ALLOCATED"
                );

                if (updated) {

                    System.out.println(
                            "Waiting booking allocated: "
                            + allocated);

                } else {

                    System.out.println(
                            "Booking status could not be updated.");
                }

            } catch (SQLException e) {

                System.out.println(
                        "Database error while updating booking: "
                        + e.getMessage());
            }
        }
    }

    // DISPLAY ALL BOOKINGS
    public synchronized void displayBookings() {

        System.out.println("===== BOOKINGS =====");

        try {

            List<Booking> savedBookings =
                    bookingDAO.findAll();

            if (savedBookings.isEmpty()) {

                System.out.println("No bookings found.");
                return;
            }

            for (Booking booking : savedBookings) {

                System.out.println(booking);
            }

        } catch (SQLException e) {

            System.out.println(
                    "Could not display bookings: "
                    + e.getMessage());
        }
    }
}
