package restaurant.notification;

import restaurant.model.Order;

public interface KitchenObserver {
    void onNewOrder(Order order);
}
