
package service;

import database.BookingDAO;
import database.ParkingTicketDAO;
import exception.InvalidTicketException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Scanner;
import model.Booking;
import model.Customer;
import model.ParkingTicket;

public class ExitService {

    private final ParkingService parkingService;
    private final BillingService billingService;
    private final ParkingTicketDAO ticketDAO;
    private final BookingDAO bookingDAO;

    public ExitService() {
        parkingService = new ParkingService();
        billingService = new BillingService();
        ticketDAO = new ParkingTicketDAO();
        bookingDAO = new BookingDAO();
    }

    // Existing method: retained for operator menu
    public void recordExit(Scanner sc) {
        processExit(sc, null);
    }

    // Customer method: used by Customer Menu option 7
    public void recordExit(Scanner sc, Customer customer) {
        if (customer == null) {
            System.out.println("Please login as a customer first.");
            return;
        }

        processExit(sc, customer);
    }

    private void processExit(Scanner sc, Customer customer) {

        System.out.println("\n------ VEHICLE EXIT ------");

        System.out.print("Enter vehicle registration number: ");
        String vehicleNumber = sc.nextLine().trim();

        if (vehicleNumber.isEmpty()) {
            System.out.println("Vehicle number cannot be empty.");
            return;
        }

        try {

            // Verify that the vehicle belongs to this customer
            if (customer != null) {

                boolean owned = bookingDAO.isVehicleOwnedByCustomer(
                        vehicleNumber,
                        customer.getUserId()
                );

                if (!owned) {
                    System.out.println(
                            "This vehicle is not registered to your account."
                    );
                    return;
                }
            }

            // First, search for an existing active ticket
            ParkingTicket ticket =
                    ticketDAO.getActiveTicketByVehicleNumber(vehicleNumber);

            // Find the latest allocated booking
            Booking booking =
                    bookingDAO.findLatestAllocatedByVehicleNumber(
                            vehicleNumber
                    );

            // If there is no ticket, create one from the allocated booking
            if (ticket == null) {

                if (booking == null) {
                    throw new InvalidTicketException(
                            "No active ticket or allocated booking found."
                    );
                }

                if (booking.getSlotId() == null
                        || booking.getSlotId().equalsIgnoreCase("NOT_ASSIGNED")) {

                    System.out.println(
                            "No parking slot is assigned to this booking."
                    );
                    return;
                }

                System.out.println(
                        "\nNo active ticket found. Creating ticket "
                        + "from your allocated booking..."
                );

                String ticketId = "SP" + System.currentTimeMillis();

                ticket = new ParkingTicket(
                        ticketId,
                        booking.getVehicleNumber(),
                        booking.getSlotId(),
                        booking.getBookingTime()
                );

                boolean saved = ticketDAO.saveTicket(ticket);

                if (!saved) {
                    System.out.println(
                            "Could not create parking ticket. "
                            + "Please try again."
                    );
                    return;
                }

                System.out.println("Parking ticket created successfully.");
            }

            LocalDateTime exitTime = LocalDateTime.now();

            long minutes = Duration.between(
                    ticket.getEntryTime(),
                    exitTime
            ).toMinutes();

            if (minutes < 0) {
                System.out.println("Invalid parking time.");
                return;
            }

            String vehicleType =
                    ticketDAO.getVehicleTypeByRegistrationNumber(
                            vehicleNumber
                    );

            if (vehicleType == null) {
                System.out.println("Unable to identify vehicle type.");
                return;
            }

            // Calculate parking fee
            double fee = billingService.calculateParkingFee(
                    vehicleType,
                    minutes
            );

            // Update ticket
            ticket.setExitTime(exitTime);
            ticket.setParkingFee(fee);
            ticket.setStatus("COMPLETED");

            boolean updated = ticketDAO.updateTicket(ticket);

            if (!updated) {
                System.out.println(
                        "Unable to update parking ticket in database."
                );
                return;
            }

            // Update booking status in MySQL
            if (booking != null) {
                boolean bookingUpdated = bookingDAO.updateStatus(
                        booking.getBookingId(),
                        "COMPLETED"
                );

                if (!bookingUpdated) {
                    System.out.println(
                            "Warning: Booking status could not be updated."
                    );
                }
            }

            // Release parking slot
            parkingService.releaseSlot(ticket.getSlotId());

            // Display bill
            System.out.println("\n");
            System.out.println("================================");
            System.out.println("          SPACEPARK BILL        ");
            System.out.println("================================");

            System.out.println("Ticket ID: " + ticket.getTicketId());
            System.out.println("Vehicle Number: " + ticket.getVehicleNumber());
            System.out.println("Slot ID: " + ticket.getSlotId());
            System.out.println("Entry Time: " + ticket.getEntryTime());
            System.out.println("Exit Time: " + ticket.getExitTime());
            System.out.println("Parking Duration: " + minutes + " minutes");

            System.out.println("--------------------------------");
            System.out.println("Total Parking Fee: Rs. " + fee);
            System.out.println("================================");

            // Process payment
            billingService.processPayment(ticket, sc);

            System.out.println(
                    "\nVehicle exit process completed."
            );

        } catch (InvalidTicketException e) {

            System.out.println("Ticket Error: " + e.getMessage());

        } catch (Exception e) {

            System.out.println(
                    "Unable to record vehicle exit: " + e.getMessage()
            );
        }
    }
}
