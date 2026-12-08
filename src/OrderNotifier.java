public class OrderNotifier {
    // Depende solo de la operacion que necesita: enviar correos.
    private final EmailSender emailSender = new EmailNotification();

    public void sendConfirmation(Order order) {
        emailSender.sendEmail("Order confirmed: " + order.getId());
    }
}
