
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

        System.out.println("\n4. AUTHENTICATION TEST");
        run("Admin login", AuthenticationTest.testAdminLogin());
        run("Customer registration", AuthenticationTest.testCustomerRegistration());

        System.out.println("\n5. VEHICLE TEST");
        run("Car creation", VehicleTest.testCarCreation());
        run("Bike creation", VehicleTest.testBikeCreation());
        run("Electric vehicle creation", VehicleTest.testElectricVehicleCreation());

        System.out.println("\n================================");
        System.out.println("       TESTING COMPLETED");
        System.out.println("================================");
    }

    private static void run(String name, boolean passed) {
        System.out.println(name + ": " + (passed ? "PASS" : "FAIL"));
    }
}
