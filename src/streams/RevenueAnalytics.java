
package streams;

import java.util.List;
import model.Payment;

public class RevenueAnalytics {

    public double calculateSuccessfulRevenue(
            List<Payment> payments) {

        return payments.stream()
                .filter(payment ->
                    "SUCCESS".equalsIgnoreCase(
                        payment.getPaymentStatus()))
                .mapToDouble(Payment::getAmount)
                .sum();
    }

    public long countSuccessfulPayments(
            List<Payment> payments) {

        return payments.stream()
                .filter(payment ->
                    "SUCCESS".equalsIgnoreCase(
                        payment.getPaymentStatus()))
                .count();
    }

    public void printRevenueSummary(List<Payment> payments) {

        System.out.println(
            "Successful Payments: "
            + countSuccessfulPayments(payments)
        );

        System.out.println(
            "Total Revenue: Rs. "
            + calculateSuccessfulRevenue(payments)
        );
    }
}
