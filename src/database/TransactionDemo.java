
package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TransactionDemo {

    public static void main(String[] args) {

        String updateName =
                "UPDATE users SET name = ? WHERE user_id = ?";

        String updateEmail =
                "UPDATE users SET email = ? WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try (PreparedStatement ps1 =
                         con.prepareStatement(updateName);
                 PreparedStatement ps2 =
                         con.prepareStatement(updateEmail)) {

                ps1.setString(1, "Transaction Demo");
                ps1.setString(2, "DEMO001");
                ps1.executeUpdate();

                ps2.setString(1, "transaction@spacepark.com");
                ps2.setString(2, "DEMO001");
                ps2.executeUpdate();

                con.commit();

                System.out.println(
                        "Transaction completed successfully."
                );

            } catch (SQLException e) {

                con.rollback();

                System.out.println(
                        "Transaction failed. Changes rolled back."
                );

                System.out.println(e.getMessage());

            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println(
                    "Database error: " + e.getMessage()
            );
        }
    }
}
