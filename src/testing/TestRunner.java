
package testing;

public class TestRunner {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("       SPACEPARK TEST RUNNER");
        System.out.println("================================");

        System.out.println("\n1. BILLING TEST");

        BillingTest.main(args);

        System.out.println("\n2. DATABASE TEST");

        DatabaseTest.main(args);

        System.out.println("\n3. FILE HANDLING TEST");

        FileHandlingTest.main(args);

        System.out.println("\n================================");
        System.out.println("       TESTING COMPLETED");
        System.out.println("================================");
    }
}
