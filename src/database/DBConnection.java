
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private DBConnection() {
        // Prevent object creation
    }

    public static Connection getConnection() throws SQLException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (ClassNotFoundException e) {

            throw new SQLException(
                    "MySQL JDBC Driver not found. Check your library!",
                    e
            );
        }

        return DriverManager.getConnection(
                DatabaseConfig.getUrl(),
                DatabaseConfig.getUser(),
                DatabaseConfig.getPassword()
        );
    }

    public static boolean testConnection() {

        try (Connection connection = getConnection()) {

            System.out.println("Database connected successfully!");
            return true;

        } catch (SQLException e) {

            System.out.println(
                    "Database connection failed: " + e.getMessage()
            );

            return false;
        }
    }
}
