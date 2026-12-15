
package streams;

import java.util.List;
import java.util.stream.Collectors;
import model.ParkingTicket;

public class StreamReportService {

    public void printActiveTickets(List<ParkingTicket> tickets) {

        List<ParkingTicket> activeTickets = tickets.stream()
                .filter(ticket ->
                    "ACTIVE".equalsIgnoreCase(ticket.getStatus()))
                .collect(Collectors.toList());

        System.out.println("Active Tickets: " + activeTickets.size());

        activeTickets.forEach(ticket -> {
            System.out.println(
                "Ticket: " + ticket.getTicketId()
                + " | Vehicle: " + ticket.getVehicleNumber()
                + " | Slot: " + ticket.getSlotId()
            );
        });
    }

    public double calculateTotalParkingFees(
            List<ParkingTicket> tickets) {

        return tickets.stream()
                .mapToDouble(ParkingTicket::getParkingFee)
                .sum();
    }
}
