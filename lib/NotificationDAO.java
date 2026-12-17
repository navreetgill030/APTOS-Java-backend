

package lib;

import java.sql.*;

public class NotificationDAO {

    // Create a notification
    public boolean addNotification(int userId, String message) {

        String sql =
                "INSERT INTO notifications (user_id, message) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, message);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Notification error: " + e.getMessage());
            return false;
        }
    }

    // View student notifications
    public void viewNotifications(int userId) {

        String sql =
                "SELECT * FROM notifications WHERE user_id = ? "
                + "ORDER BY created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\n--- NOTIFICATIONS ---");

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println("Message: " + rs.getString("message"));
                    System.out.println("Read: " + rs.getBoolean("is_read"));
                    System.out.println("Date: " + rs.getTimestamp("created_at"));
                    System.out.println("--------------------------");
                }

                if (!found) {
                    System.out.println("No notifications found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error viewing notifications: " + e.getMessage());
        }
    }
}
