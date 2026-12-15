
package database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class ResultSetDemo {

    public static void main(String[] args) {

        String sql = "SELECT * FROM users";

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            ResultSetMetaData metadata = rs.getMetaData();

            int columnCount = metadata.getColumnCount();

            System.out.println("------ DATABASE RECORDS ------");

            while (rs.next()) {

                for (int i = 1; i <= columnCount; i++) {

                    System.out.print(
                            metadata.getColumnName(i) + ": "
                                    + rs.getString(i) + " | "
                    );
                }

                System.out.println();
            }

        } catch (SQLException e) {
            System.out.println("ResultSet error: " + e.getMessage());
        }
    }
}
