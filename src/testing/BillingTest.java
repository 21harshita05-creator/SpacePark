
package testing;

import model.Payment;

public class BillingTest {

    public static void main(String[] args) {

        System.out.println("=== BILLING TEST ===");

        try {
            Payment payment = new Payment(
                "PAYTEST001",
                "TKT001",
                500.0,
                "Cash"
            );

            if (payment.getAmount() == 500.0) {
                System.out.println("PASS: Payment amount test");
            } else {
                System.out.println("FAIL: Payment amount test");
            }

            if ("Pending".equals(payment.getPaymentStatus())) {
                System.out.println("PASS: Initial payment status test");
            } else {
                System.out.println("FAIL: Initial payment status test");
            }

            payment.setPaymentStatus("SUCCESS");

            if ("SUCCESS".equals(payment.getPaymentStatus())) {
                System.out.println("PASS: Payment status update test");
            } else {
                System.out.println("FAIL: Payment status update test");
            }

        } catch (Exception e) {
            System.out.println("Billing test error: " + e.getMessage());
        }
    }
}
