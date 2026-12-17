

package lib;

import java.sql.*;

public class CreditDAO {

    // Add credits to student
    public boolean addCredits(int userId, int amount) {

        if (amount <= 0) {
            return false;
        }

        String updateSQL =
                "UPDATE users SET credits = credits + ? WHERE id = ?";

        String historySQL =
                "INSERT INTO credit_transactions "
                + "(user_id, amount, transaction_type, description) "
                + "VALUES (?, ?, 'EARNED', 'Credits added')";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try (PreparedStatement update = con.prepareStatement(updateSQL);
                 PreparedStatement history = con.prepareStatement(historySQL)) {

                update.setInt(1, amount);
                update.setInt(2, userId);

                if (update.executeUpdate() == 0) {
                    con.rollback();
                    return false;
                }

                history.setInt(1, userId);
                history.setInt(2, amount);
                history.executeUpdate();

                con.commit();
                return true;

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }

        } catch (SQLException e) {
            System.out.println("Credit error: " + e.getMessage());
            return false;
        }
    }

    // Deduct credits from student
    public boolean spendCredits(int userId, int amount) {

        if (amount <= 0) {
            return false;
        }

        String updateSQL =
                "UPDATE users SET credits = credits - ? "
                + "WHERE id = ? AND credits >= ?";

        String historySQL =
                "INSERT INTO credit_transactions "
                + "(user_id, amount, transaction_type, description) "
                + "VALUES (?, ?, 'SPENT', 'Credits spent')";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try (PreparedStatement update = con.prepareStatement(updateSQL);
                 PreparedStatement history = con.prepareStatement(historySQL)) {

                update.setInt(1, amount);
                update.setInt(2, userId);
                update.setInt(3, amount);

                if (update.executeUpdate() == 0) {
                    con.rollback();
                    System.out.println("Insufficient credits!");
                    return false;
                }

                history.setInt(1, userId);
                history.setInt(2, amount);
                history.executeUpdate();

                con.commit();
                return true;

            } catch (SQLException e) {
                con.rollback();
                throw e;
            }

        } catch (SQLException e) {
            System.out.println("Credit error: " + e.getMessage());
            return false;
        }
    }
}
