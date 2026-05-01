package restaurant.notification;

import restaurant.model.Order;

import java.util.ArrayList;
import java.util.List;

public class KitchenDisplay implements KitchenObserver {
    private final List<Order> receivedOrders = new ArrayList<>();

    @Override
    public void onNewOrder(Order order) {
        receivedOrders.add(order);
        System.out.println("[Kitchen Display] New order received: " + order);
    }

    public List<Order> getReceivedOrders() {
        return List.copyOf(receivedOrders);
    }

    public boolean hasReceived(Order order) {
        return receivedOrders.contains(order);
    }
}
