
package service;

import java.util.List;

import model.Customer;
import model.ParkingTicket;
import database.ReportDAO;

public class ReportService {

    private final ReportDAO reportDAO = new ReportDAO();

    // CUSTOMER PARKING HISTORY
    public void viewCustomerHistory(Customer customer) {

        System.out.println(
                "\n------ CUSTOMER PARKING HISTORY ------"
        );

        if (customer == null) {
            System.out.println("Invalid customer.");
            return;
        }

        System.out.println("Customer: " + customer.getName());
        System.out.println("Customer ID: " + customer.getUserId());

        System.out.println(
                "Customer-specific parking history is not yet "
                        + "connected to database ownership records."
        );
    }

    // PARKING REPORT
    public void generateParkingReport() {

        System.out.println("\n========== PARKING REPORT ==========");

        int activeVehicles = reportDAO.getActiveTicketCount();
        int completedVehicles = reportDAO.getCompletedTicketCount();

        System.out.println(
                "Currently Parked Vehicles: " + activeVehicles
        );

        System.out.println(
                "Completed Parking Sessions: " + completedVehicles
        );

        System.out.println(
                "Total Parking Records: "
                        + (activeVehicles + completedVehicles)
        );
    }

    // REVENUE REPORT
    public void generateRevenueReport() {

        System.out.println("\n========== REVENUE REPORT ==========");

        double totalRevenue = reportDAO.getTotalRevenue();

        System.out.println(
                "Total Revenue: Rs. " + totalRevenue
        );
    }
}
