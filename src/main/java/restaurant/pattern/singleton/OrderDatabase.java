package restaurant.pattern.singleton;

import restaurant.model.Order;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrderDatabase {
    private static OrderDatabase instance;
    private final List<Order> orders = new ArrayList<>();

    private OrderDatabase() {
    }

    public static synchronized OrderDatabase getInstance() {
        if (instance == null) {
            instance = new OrderDatabase();
        }
        return instance;
    }

    static synchronized void resetInstance() {
        instance = null;
    }

    public void saveOrder(Order order) {
        if (order == null)
            throw new IllegalArgumentException("Order cannot be null");
        orders.add(order);
    }

    public boolean containsOrder(Order order) {
        return orders.contains(order);
    }

    public List<Order> getAllOrders() {
        return Collections.unmodifiableList(orders);
    }

    public int size() {
        return orders.size();
    }

    public void clear() {
        orders.clear();
    }
}
