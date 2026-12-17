
package lib;

import java.sql.*;
import java.util.ArrayList;

public class OpportunityDAO {

    // Add a new opportunity
    public boolean addOpportunity(Opportunity opportunity) {

        String sql = "INSERT INTO opportunities "
                + "(owner_id, category, title, description, required_skills, credit_reward, max_members) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, opportunity.getOwnerId());
            ps.setString(2, opportunity.getCategory());
            ps.setString(3, opportunity.getTitle());
            ps.setString(4, opportunity.getDescription());
            ps.setString(5, opportunity.getRequiredSkills());
            ps.setInt(6, opportunity.getCreditReward());
            ps.setInt(7, opportunity.getMaxMembers());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error adding opportunity: " + e.getMessage());
            return false;
        }
    }

    // View all open opportunities
    public ArrayList<Opportunity> getOpenOpportunities() {

        ArrayList<Opportunity> opportunities = new ArrayList<>();

        String sql = "SELECT * FROM opportunities WHERE status = 'OPEN'";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Opportunity opportunity = new Opportunity(
                    rs.getInt("id"),
                    rs.getInt("owner_id"),
                    rs.getString("category"),
                    rs.getString("title"),
                    rs.getString("description"),
                    rs.getString("required_skills"),
                    rs.getInt("credit_reward"),
                    rs.getInt("max_members"),
                    rs.getString("status")
                );

                opportunities.add(opportunity);
            }

        } catch (SQLException e) {
            System.out.println("Error viewing opportunities: " + e.getMessage());
        }

        return opportunities;
    }
}
