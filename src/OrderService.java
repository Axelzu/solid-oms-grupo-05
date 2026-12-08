public class OrderService {
    private final OrderRepository repository;
    private final DiscountCalculator discounts = new DiscountCalculator();
    private final InvoiceGenerator invoices = new InvoiceGenerator();
    private final OrderNotifier notifier = new OrderNotifier();

    // El repositorio se recibe desde el exterior (inyeccion por constructor).
    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public long processOrder(Order order, Payment payment) {
        long amount = discounts.finalAmount(order);
        long collected = payment.pay(amount);
        repository.save(order);
        System.out.println(invoices.generateInvoice(order, amount, collected));
        notifier.sendConfirmation(order);
        return collected;
    }
    public Order findOrder(String id) { return repository.find(id); }
}
