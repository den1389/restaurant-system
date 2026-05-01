package restaurant.pattern.factory;

import restaurant.model.Customer;
import restaurant.model.Dish;
import restaurant.model.Order;
import restaurant.model.OrderType;

import java.util.List;

public class OrderFactory {

    public static Order createRegularOrder(Customer customer, List<Dish> dishes) {
        Order order = new Order(customer, OrderType.REGULAR);
        dishes.forEach(order::addDish);
        return order;
    }

    public static Order createBulkOrder(Customer customer, List<Dish> dishes) {
        if (dishes == null || dishes.isEmpty()) {
            throw new IllegalArgumentException("Bulk order requires at least one dish");
        }
        Order order = new Order(customer, OrderType.BULK);
        dishes.forEach(order::addDish);
        return order;
    }

    public static Order createOrder(Customer customer, OrderType type, List<Dish> dishes) {
        return switch (type) {
            case REGULAR -> createRegularOrder(customer, dishes);
            case BULK -> createBulkOrder(customer, dishes);
        };
    }
}
