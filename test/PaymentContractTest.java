public class PaymentContractTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }
    public static void main(String[] args) {
        // Escenarios de la tabla: pedido sin descuento (OTHER) de 10000 centavos.
        OrderService service = new OrderService(new MemoryOrderRepository());
        Order card = new Order("L1", 10000, "OTHER");
        Order deferred = new Order("L2", 10000, "OTHER");
        check("CreditCardPayment cobra 10000", service.processOrder(card, new CreditCardPayment()) == 10000);
        check("DeferredPayment cobra 0", service.processOrder(deferred, new DeferredPayment()) == 0);
        check("Pedido con tarjeta almacenado", service.findOrder("L1") == card);
        check("Pedido diferido almacenado", service.findOrder("L2") == deferred);

        // Contrato comun: cualquier Payment devuelve un cobro entre 0 y el monto.
        Payment[] payments = { new CreditCardPayment(), new DeferredPayment() };
        for (Payment payment : payments) {
            long collected = payment.pay(10000);
            check("Contrato de " + payment.getClass().getSimpleName(),
                  collected >= 0 && collected <= 10000);
        }
        System.out.println("Passed: " + passed);
    }
}
