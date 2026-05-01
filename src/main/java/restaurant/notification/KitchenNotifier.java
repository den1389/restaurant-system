package restaurant.notification;

import restaurant.model.Order;

import java.util.ArrayList;
import java.util.List;

public class KitchenNotifier {
    private final List<KitchenObserver> observers = new ArrayList<>();

    public void subscribe(KitchenObserver observer) {
        if (observer != null)
            observers.add(observer);
    }

    public void unsubscribe(KitchenObserver observer) {
        observers.remove(observer);
    }

    public void notifyKitchen(Order order) {
        for (KitchenObserver observer : observers) {
            observer.onNewOrder(order);
        }
    }

    public int observerCount() {
        return observers.size();
    }
}
