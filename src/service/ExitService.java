
package service;

import exception.InvalidTicketException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Scanner;
import model.ParkingTicket;

public class ExitService {

    private final ParkingService parkingService;
    private final BillingService billingService;

    public ExitService() {

        parkingService = new ParkingService();
        billingService = new BillingService();
    }

    // RECORD VEHICLE EXIT AND GENERATE BILL
    public void recordExit(Scanner sc) {

        System.out.println("\n------ VEHICLE EXIT ------");

        System.out.print(
                "Enter vehicle registration number: "
        );

        String vehicleNumber = sc.nextLine().trim();

        if (vehicleNumber.isEmpty()) {

            System.out.println(
                    "Vehicle number cannot be empty."
            );

            return;
        }

        try {

            // Find active parking ticket
            ParkingTicket ticket =
                    EntryService.findActiveTicket(vehicleNumber);

            // Capture actual exit time
            LocalDateTime exitTime = LocalDateTime.now();

            // Calculate parking duration
            long minutes = Duration.between(
                    ticket.getEntryTime(),
                    exitTime
            ).toMinutes();

            if (minutes < 0) {

                System.out.println("Invalid parking time.");
                return;
            }

            // Get vehicle type
            String vehicleType =
                    EntryService.getVehicleType(ticket);

            if (vehicleType == null) {

                System.out.println(
                        "Unable to identify vehicle type."
                );

                return;
            }

            // Calculate parking fee
            double fee = billingService.calculateParkingFee(
                    vehicleType,
                    minutes
            );

            // Release parking slot
            parkingService.releaseSlot(ticket.getSlotId());

            // Update ticket details
            ticket.setExitTime(exitTime);
            ticket.setParkingFee(fee);
            ticket.setStatus("COMPLETED");

            // Update associated booking
            EntryService.completeBooking(ticket.getTicketId());

            // Display parking bill
            System.out.println("\n");
            System.out.println("================================");
            System.out.println("          SPACEPARK BILL        ");
            System.out.println("================================");

            System.out.println(
                    "Ticket ID: " + ticket.getTicketId()
            );

            System.out.println(
                    "Vehicle Number: " + ticket.getVehicleNumber()
            );

            System.out.println(
                    "Slot ID: " + ticket.getSlotId()
            );

            System.out.println(
                    "Entry Time: " + ticket.getEntryTime()
            );

            System.out.println(
                    "Exit Time: " + ticket.getExitTime()
            );

            System.out.println(
                    "Parking Duration: " + minutes + " minutes"
            );

            System.out.println("--------------------------------");

            System.out.println(
                    "Total Parking Fee: Rs. " + fee
            );

            System.out.println("================================");

            // Process payment
            billingService.processPayment(ticket, sc);

            System.out.println(
                    "\nVehicle exit process completed."
            );

        } catch (InvalidTicketException e) {

            System.out.println(
                    "Ticket Error: " + e.getMessage()
            );

        } catch (Exception e) {

            System.out.println(
                    "Unable to record vehicle exit: "
                    + e.getMessage()
            );
        }
    }
}
