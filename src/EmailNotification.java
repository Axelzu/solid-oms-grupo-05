public class EmailNotification implements EmailSender {
    // Solo implementa el canal que realmente soporta: correo electronico.
    public void sendEmail(String message) { System.out.println("EMAIL: " + message); }
}
