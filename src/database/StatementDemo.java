
package database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StatementDemo {

    public static void main(String[] args) {

        String sql = "SELECT user_id, name, email FROM users";

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("------ USER RECORDS ------");

            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getString("user_id")
                        + ", Name: " + rs.getString("name")
                        + ", Email: " + rs.getString("email")
                );
            }

        } catch (SQLException e) {
            System.out.println("Statement error: " + e.getMessage());
        }
    }
}
