
package lib;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ApplicationDAO {

    public boolean applyForOpportunity(int opportunityId, int studentId) {

        String checkSql =
                "SELECT owner_id FROM opportunities WHERE id = ?";

        String insertSql =
                "INSERT INTO applications (opportunity_id, applicant_id) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            // Check opportunity owner
            try (PreparedStatement checkPs = con.prepareStatement(checkSql)) {

                checkPs.setInt(1, opportunityId);

                try (ResultSet rs = checkPs.executeQuery()) {

                    if (!rs.next()) {
                        System.out.println("Opportunity does not exist.");
                        return false;
                    }

                    int ownerId = rs.getInt("owner_id");

                    if (ownerId == studentId) {
                        System.out.println(
                                "You cannot apply for your own opportunity!");
                        return false;
                    }
                }
            }

            // Insert application
            try (PreparedStatement insertPs =
                         con.prepareStatement(insertSql)) {

                insertPs.setInt(1, opportunityId);
                insertPs.setInt(2, studentId);

                return insertPs.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Application failed: " + e.getMessage());
            return false;
        }
    }
}
