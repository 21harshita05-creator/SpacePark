
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {

        String url = DatabaseConfig.getUrl();
        String username = DatabaseConfig.getUsername();
        String password = DatabaseConfig.getPassword();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                    "MySQL JDBC Driver not found.", e
            );
        }

        return DriverManager.getConnection(
                url, username, password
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
