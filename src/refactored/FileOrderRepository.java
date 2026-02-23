package refactored;

import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

public class FileOrderRepository implements OrderRepository {
    private final List<Order> orders = new ArrayList<>();

    @Override
    public void save(Order order) {
        orders.add(order);
        appendOrderToFile(order);
    }

    private void appendOrderToFile(Order order) {
        try (var fileWriter = new FileWriter("orders.txt", true)) {
            fileWriter.write(order.getId() + "," + order.getCustomer() + "," + order.getTotal() + "\n");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Order> findAll() {
        return orders;
    }

    @Override
    public Order findById(String orderId) {
        return orders.stream()
                .filter(order -> order.getId().equals(orderId))
                .findFirst()
                .orElse(null);
    }
}
