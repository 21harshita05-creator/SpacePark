
package database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import util.DBConnection;

public class DatabaseInitializer {

    public static void initialize() throws SQLException {

        String createUsersTable =
            "CREATE TABLE IF NOT EXISTS users (" +
            "user_id VARCHAR(20) PRIMARY KEY, " +
            "name VARCHAR(100) NOT NULL, " +
            "email VARCHAR(150) NOT NULL UNIQUE, " +
            "password VARCHAR(255) NOT NULL, " +
            "phone_number VARCHAR(20) NOT NULL, " +
            "role VARCHAR(20) NOT NULL, " +
            "admin_role VARCHAR(50), " +
            "shift VARCHAR(30), " +
            "membership_type VARCHAR(30) DEFAULT 'Regular'" +
            ") ENGINE=InnoDB";

        try (Connection connection = DBConnection.getConnection();
             Statement statement = connection.createStatement()) {

            statement.executeUpdate(createUsersTable);

            System.out.println(
                "Users table initialized successfully!"
            );
        }
    }
}
