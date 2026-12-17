

package lib;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ApplicationDAO {

    public boolean applyForOpportunity(int opportunityId, int studentId) {

        String sql = "INSERT INTO applications "
                + "(opportunity_id, applicant_id) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, opportunityId);
            ps.setInt(2, studentId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Application failed: " + e.getMessage());
            return false;
        }
    }
}
