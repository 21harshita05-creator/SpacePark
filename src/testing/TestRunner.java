
package testing;

public class TestRunner {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("====================================");
        System.out.println("        SPACEPARK TEST RUNNER");
        System.out.println("====================================");

        // 1. AUTHENTICATION TEST
        System.out.println("\n1. AUTHENTICATION TEST");

        run("Admin Login", AuthenticationTest.testAdminLogin());
        run("Customer Registration",
                AuthenticationTest.testCustomerRegistration());

        // 2. VEHICLE TEST
        System.out.println("\n2. VEHICLE TEST");

        run("Car Creation", VehicleTest.testCarCreation());
        run("Bike Creation", VehicleTest.testBikeCreation());
        run("Electric Vehicle Creation",
                VehicleTest.testElectricVehicleCreation());

        // 3. PARKING ALLOCATION TEST
        System.out.println("\n3. PARKING ALLOCATION TEST");
        ParkingAllocationTest.main(args);

        // 4. BOOKING TEST
        System.out.println("\n4. BOOKING TEST");
        BookingTest.main(args);

        // 5. THREADING TEST
        System.out.println("\n5. THREADING TEST");
        ThreadingTest.main(args);

        // 6. BILLING TEST
        System.out.println("\n6. BILLING TEST");
        BillingTest.main(args);

        // 7. DATABASE TEST
        System.out.println("\n7. DATABASE TEST");
        DatabaseTest.main(args);

        // 8. FILE HANDLING TEST
        System.out.println("\n8. FILE HANDLING TEST");
        FileHandlingTest.main(args);

        System.out.println("\n====================================");
        System.out.println("       TESTING COMPLETED");
        System.out.println("====================================");
    }

    private static void run(String name, boolean passed) {

        if (passed) {
            System.out.println(name + ": PASS");
        } else {
            System.out.println(name + ": FAIL");
        }
    }
}
