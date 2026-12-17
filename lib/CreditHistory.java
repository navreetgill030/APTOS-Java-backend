

package lib;

import java.sql.*;

public class CreditHistory {

    public void showHistory(int userId) {

        String sql =
                "SELECT * FROM credit_transactions "
                + "WHERE user_id = ? ORDER BY created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\n--- CREDIT TRANSACTION HISTORY ---");

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println("Amount: " + rs.getInt("amount"));
                    System.out.println("Type: " + rs.getString("transaction_type"));
                    System.out.println("Description: " + rs.getString("description"));
                    System.out.println("Date: " + rs.getTimestamp("created_at"));
                    System.out.println("--------------------------");
                }

                if (!found) {
                    System.out.println("No transactions found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("History error: " + e.getMessage());
        }
    }
}
