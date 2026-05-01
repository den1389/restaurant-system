package restaurant.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class Order {
    private final String id;
    private final Customer customer;
    private final List<Dish> dishes;
    private final OrderType type;

    public Order(Customer customer, OrderType type) {
        if (customer == null)
            throw new IllegalArgumentException("Customer required");
        this.id = UUID.randomUUID().toString();
        this.customer = customer;
        this.dishes = new ArrayList<>();
        this.type = type;
    }

    public void addDish(Dish dish) {
        if (dish == null)
            throw new IllegalArgumentException("Dish cannot be null");
        dishes.add(dish);
    }

    public boolean containsDish(Dish dish) {
        return dishes.contains(dish);
    }

    public List<Dish> getDishes() {
        return Collections.unmodifiableList(dishes);
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getId() {
        return id;
    }

    public OrderType getType() {
        return type;
    }

    public double getTotalPrice() {
        return dishes.stream().mapToDouble(Dish::getPrice).sum();
    }

    @Override
    public String toString() {
        return "Order{id=" + id.substring(0, 8) + ", customer=" + customer.getName()
                + ", dishes=" + dishes.size() + ", type=" + type + "}";
    }
}
