package refactored;

public class OrderService {
    private final OrderRepository repository;
    private final NotificationService notifier;
    private final DiscountStrategy discountStrategy;

    public OrderService(OrderRepository repository,
            NotificationService notifier,
            DiscountStrategy discountStrategy) {
        this.repository = repository;
        this.notifier = notifier;
        this.discountStrategy = discountStrategy;
    }

    public Order createOrder(String customer, String product,
            double price, int quantity) {
        double total = calculateTotal(price, quantity);
        String orderId = generateOrderId();
        Order order = new Order(orderId, customer, product, total);
        repository.save(order);
        notifier.notify(customer, buildOrderCreatedMessage(orderId));
        return order;
    }

    private double calculateTotal(double price, int quantity) {
        return discountStrategy.applyDiscount(price * quantity);
    }

    private String generateOrderId() {
        return "ORD-" + System.currentTimeMillis();
    }

    private String buildOrderCreatedMessage(String orderId) {
        return "Su pedido " + orderId + " ha sido creado.";
    }
}
