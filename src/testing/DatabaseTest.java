
package testing;

import database.DBConnection;

public class DatabaseTest {

    public static void main(String[] args) {

        System.out.println("=== DATABASE TEST ===");

        try {
            boolean connected = DBConnection.testConnection();

            if (connected) {
                System.out.println("PASS: Database connection successful");
            } else {
                System.out.println("FAIL: Database connection failed");
            }

        } catch (Exception e) {
            System.out.println("Database test error: " + e.getMessage());
        }
    }
}
