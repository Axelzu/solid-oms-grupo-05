public class OrderNotifier {
    private final NotificationService notifications = new EmailNotification();

    public void sendConfirmation(Order order) {
        notifications.sendEmail("Order confirmed: " + order.getId());
    }
}
