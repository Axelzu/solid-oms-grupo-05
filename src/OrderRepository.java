public interface OrderRepository {
    // Contrato de almacenamiento y consulta de pedidos:
    // - save: guarda el pedido usando su id como clave (si el id ya existe, lo reemplaza).
    // - find: devuelve el mismo pedido guardado con ese id, o null si no existe.
    void save(Order order);
    Order find(String id);
}
