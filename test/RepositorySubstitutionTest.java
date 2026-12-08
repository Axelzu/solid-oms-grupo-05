public class RepositorySubstitutionTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }

    // Los mismos escenarios se ejecutan con cualquier implementacion de OrderRepository,
    // usando la misma clase OrderService sin modificarla.
    private static void verify(String label, OrderRepository repository) {
        OrderService service = new OrderService(repository);
        Order order = new Order("R1", 10000, "REGULAR");
        check(label + ": pedido procesado", service.processOrder(order, new CreditCardPayment()) == 9500);
        check(label + ": pedido consultado", service.findOrder("R1") == order);
        check(label + ": almacenado en el repositorio recibido", repository.find("R1") == order);
        check(label + ": pedido inexistente devuelve null", service.findOrder("missing") == null);
    }

    public static void main(String[] args) {
        verify("Memoria", new MemoryOrderRepository());
        verify("Alternativo", new ListOrderRepository());
        System.out.println("Passed: " + passed);
    }
}
