
package lib;

public class NotificationHandler {

    private NotificationDAO dao = new NotificationDAO();

    public void sendNotification(int userId, String message) {
        dao.addNotification(userId, message);
    }

    public void showNotifications(User user) {
        dao.viewNotifications(user.getId());
    }
}
