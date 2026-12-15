
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import database.DatabaseConfig;

public class DBConnection {

    // Establish connection with MySQL database
    public static Connection getConnection() throws SQLException {

        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (ClassNotFoundException e) {

            throw new SQLException(
                "MySQL JDBC Driver not found. Check your library!",
                e
            );
        }

        // Get database connection using centralized configuration
        return DriverManager.getConnection(
            DatabaseConfig.getUrl(),
            DatabaseConfig.getUser(),
            DatabaseConfig.getPassword()
        );
    }
}
