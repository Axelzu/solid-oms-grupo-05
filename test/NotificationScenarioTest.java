import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class NotificationScenarioTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }
    public static void main(String[] args) {
        // Captura la salida para verificar facturas y confirmaciones por correo.
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer));
        OrderService service = new OrderService(new MemoryOrderRepository());
        long regular = service.processOrder(new Order("A01", 10000, "REGULAR"), new CreditCardPayment());
        long premium = service.processOrder(new Order("A02", 20000, "PREMIUM"), new DeferredPayment());
        long vip = service.processOrder(new Order("A03", 10000, "VIP"), new CreditCardPayment());
        System.setOut(original);
        String output = buffer.toString();
        System.out.print(output);

        check("REGULAR con pago inmediato", regular == 9500
              && output.contains("INVOICE A01 | total cents=9500 | collected cents=9500")
              && output.contains("EMAIL: Order confirmed: A01"));
        check("PREMIUM con pago diferido", premium == 0
              && output.contains("INVOICE A02 | total cents=18000 | collected cents=0")
              && output.contains("EMAIL: Order confirmed: A02"));
        check("VIP con descuento del 20 %", vip == 8000
              && output.contains("INVOICE A03 | total cents=8000 | collected cents=8000")
              && output.contains("EMAIL: Order confirmed: A03"));

        // ISP: EmailNotification solo ofrece el canal que soporta.
        Object email = new EmailNotification();
        check("EmailNotification no implementa SMS", !(email instanceof SmsSender));
        check("EmailNotification no implementa Push", !(email instanceof PushSender));
        System.out.println("Passed: " + passed);
    }
}
