import java.util.ArrayList;
import java.util.List;

public class ListOrderRepository implements OrderRepository {
    // Implementacion alternativa: usa una lista en lugar de un mapa.
    private final List<Order> orders = new ArrayList<>();

    public void save(Order order) {
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getId().equals(order.getId())) {
                orders.set(i, order);
                return;
            }
        }
        orders.add(order);
    }

    public Order find(String id) {
        for (Order order : orders) {
            if (order.getId().equals(id)) return order;
        }
        return null;
    }
}
