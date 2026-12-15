
package service;

import database.ReportDAO;
import model.Customer;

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

        reportDAO.displayCustomerHistory(customer.getUserId());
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
