

package lib;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class StudentAnalytics {

    public void showAnalytics() {

        String sql = "SELECT "
                + "(SELECT COUNT(*) FROM users) AS students, "
                + "(SELECT COUNT(*) FROM opportunities) AS opportunities, "
                + "(SELECT COUNT(*) FROM applications) AS applications, "
                + "(SELECT COALESCE(SUM(credits), 0) FROM users) AS credits";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) {

                Analytics analytics = new Analytics(
                    rs.getInt("students"),
                    rs.getInt("opportunities"),
                    rs.getInt("applications"),
                    rs.getInt("credits")
                );

                analytics.display();
            }

        } catch (Exception e) {
            System.out.println("Analytics error: " + e.getMessage());
        }
    }
}
