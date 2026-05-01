package restaurant;

import org.junit.jupiter.api.*;
import restaurant.menu.Menu;
import restaurant.model.*;
import restaurant.notification.KitchenDisplay;
import restaurant.notification.KitchenNotifier;
import restaurant.pattern.factory.OrderFactory;
import restaurant.pattern.singleton.OrderDatabase;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.DisplayName.class)
class RestaurantSystemTest {

    private Menu menu;
    private Customer customer;
    private Dish pizza;
    private Dish burger;
    private KitchenNotifier notifier;
    private KitchenDisplay display;

    @BeforeEach
    void setUp() {
        menu = new Menu();
        customer = new Customer("Олена", "+380991234567");
        pizza = new Dish("Піца Маргарита", 150.0);
        burger = new Dish("Бургер", 120.0);
        notifier = new KitchenNotifier();
        display = new KitchenDisplay();
        // Reset singleton between tests
        OrderDatabase.resetInstance();
    }

    // PART 1 — basic object creation & interaction

    @Test
    @DisplayName("1. Can create a Dish with valid name and price")
    void testCreateDish() {
        assertEquals("Піца Маргарита", pizza.getName());
        assertEquals(150.0, pizza.getPrice());
    }

    @Test
    @DisplayName("2. Dish throws on blank name")
    void testDishInvalidName() {
        assertThrows(IllegalArgumentException.class, () -> new Dish("", 100));
    }

    @Test
    @DisplayName("3. Dish throws on negative price")
    void testDishNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> new Dish("Soup", -5));
    }

    @Test
    @DisplayName("4. Can create Customer with name and contact")
    void testCreateCustomer() {
        assertEquals("Олена", customer.getName());
        assertEquals("+380991234567", customer.getContactInfo());
    }

    @Test
    @DisplayName("5. Customer throws on blank name")
    void testCustomerBlankName() {
        assertThrows(IllegalArgumentException.class, () -> new Customer("", ""));
    }

    @Test
    @DisplayName("6. Can add Dish to Menu and contains it")
    void testAddDishToMenu() {
        menu.addDish(pizza);
        assertTrue(menu.containsDish(pizza));
        assertEquals(1, menu.size());
    }

    @Test
    @DisplayName("7. Menu isEmpty returns true when empty")
    void testEmptyMenu() {
        assertTrue(menu.isEmpty());
    }

    @Test
    @DisplayName("8. Can add multiple dishes to Menu")
    void testAddMultipleDishesToMenu() {
        menu.addDish(pizza);
        menu.addDish(burger);
        assertEquals(2, menu.size());
        assertTrue(menu.containsDish(pizza));
        assertTrue(menu.containsDish(burger));
    }

    @Test
    @DisplayName("9. Can remove a Dish from Menu")
    void testRemoveDishFromMenu() {
        menu.addDish(pizza);
        boolean removed = menu.removeDish(pizza);
        assertTrue(removed);
        assertFalse(menu.containsDish(pizza));
    }

    @Test
    @DisplayName("10. Can create Order and associate with Customer")
    void testCreateOrderWithCustomer() {
        Order order = new Order(customer, OrderType.REGULAR);
        assertNotNull(order.getId());
        assertEquals(customer, order.getCustomer());
        assertEquals(OrderType.REGULAR, order.getType());
    }

    // PART 2 — TDD functional scenarios

    @Test
    @DisplayName("11. Can add Dish to Order and retrieve it")
    void testAddDishToOrder() {
        Order order = new Order(customer, OrderType.REGULAR);
        order.addDish(pizza);
        assertTrue(order.containsDish(pizza));
        assertEquals(1, order.getDishes().size());
    }

    @Test
    @DisplayName("12. Order total price is sum of dish prices")
    void testOrderTotalPrice() {
        Order order = new Order(customer, OrderType.REGULAR);
        order.addDish(pizza); // 150
        order.addDish(burger); // 120
        assertEquals(270.0, order.getTotalPrice(), 0.001);
    }

    @Test
    @DisplayName("13. Order with no dishes has zero total")
    void testEmptyOrderTotalPrice() {
        Order order = new Order(customer, OrderType.REGULAR);
        assertEquals(0.0, order.getTotalPrice(), 0.001);
    }

    @Test
    @DisplayName("14. Order throws when customer is null")
    void testOrderNullCustomer() {
        assertThrows(IllegalArgumentException.class, () -> new Order(null, OrderType.REGULAR));
    }

    @Test
    @DisplayName("15. KitchenNotifier notifies subscribed display on new order")
    void testKitchenNotification() {
        notifier.subscribe(display);
        Order order = new Order(customer, OrderType.REGULAR);
        order.addDish(pizza);
        notifier.notifyKitchen(order);
        assertTrue(display.hasReceived(order));
    }

    @Test
    @DisplayName("16. KitchenNotifier does NOT notify after unsubscribe")
    void testKitchenUnsubscribe() {
        notifier.subscribe(display);
        notifier.unsubscribe(display);
        Order order = new Order(customer, OrderType.REGULAR);
        notifier.notifyKitchen(order);
        assertFalse(display.hasReceived(order));
    }

    @Test
    @DisplayName("17. Empty menu reports isEmpty correctly")
    void testMenuDoesNotContainUnaddedDish() {
        assertFalse(menu.containsDish(pizza));
    }

    @Test
    @DisplayName("18. Order getDishes returns unmodifiable list")
    void testOrderDishesIsUnmodifiable() {
        Order order = new Order(customer, OrderType.REGULAR);
        order.addDish(pizza);
        assertThrows(UnsupportedOperationException.class,
                () -> order.getDishes().add(burger));
    }

    // PART 3 — Design pattern tests

    // Singleton

    @Test
    @DisplayName("19. [Singleton] Two getInstance() calls return same object")
    void testSingletonSameInstance() {
        OrderDatabase db1 = OrderDatabase.getInstance();
        OrderDatabase db2 = OrderDatabase.getInstance();
        assertSame(db1, db2, "Singleton must return the identical instance");
    }

    @Test
    @DisplayName("20. [Singleton] Order saved in one reference is visible via other")
    void testSingletonSharedState() {
        OrderDatabase db1 = OrderDatabase.getInstance();
        Order order = new Order(customer, OrderType.REGULAR);
        db1.saveOrder(order);

        OrderDatabase db2 = OrderDatabase.getInstance();
        assertTrue(db2.containsOrder(order));
        assertEquals(1, db2.size());
    }

    @Test
    @DisplayName("21. [Singleton] Throws on null order save")
    void testSingletonNullOrder() {
        assertThrows(IllegalArgumentException.class,
                () -> OrderDatabase.getInstance().saveOrder(null));
    }

    // Factory

    @Test
    @DisplayName("22. [Factory] Creates REGULAR order with correct type")
    void testFactoryRegularOrder() {
        Order order = OrderFactory.createRegularOrder(customer, List.of(pizza, burger));
        assertEquals(OrderType.REGULAR, order.getType());
        assertEquals(2, order.getDishes().size());
        assertEquals(customer, order.getCustomer());
    }

    @Test
    @DisplayName("23. [Factory] Creates BULK order with correct type")
    void testFactoryBulkOrder() {
        Order order = OrderFactory.createBulkOrder(customer, List.of(pizza, burger, pizza));
        assertEquals(OrderType.BULK, order.getType());
        assertEquals(3, order.getDishes().size());
    }

    @Test
    @DisplayName("24. [Factory] Bulk order with empty dishes throws")
    void testFactoryBulkEmptyThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> OrderFactory.createBulkOrder(customer, List.of()));
    }

    @Test
    @DisplayName("25. [Factory] Generic createOrder dispatches by type")
    void testFactoryGenericDispatch() {
        Order regular = OrderFactory.createOrder(customer, OrderType.REGULAR, List.of(pizza));
        Order bulk = OrderFactory.createOrder(customer, OrderType.BULK, List.of(pizza));
        assertEquals(OrderType.REGULAR, regular.getType());
        assertEquals(OrderType.BULK, bulk.getType());
    }

    // Observer

    @Test
    @DisplayName("26. [Observer] Multiple observers all receive notification")
    void testObserverMultipleSubscribers() {
        KitchenDisplay display2 = new KitchenDisplay();
        notifier.subscribe(display);
        notifier.subscribe(display2);

        Order order = new Order(customer, OrderType.REGULAR);
        notifier.notifyKitchen(order);

        assertTrue(display.hasReceived(order));
        assertTrue(display2.hasReceived(order));
    }

    @Test
    @DisplayName("27. [Observer] Observer count reflects subscribe/unsubscribe")
    void testObserverCount() {
        assertEquals(0, notifier.observerCount());
        notifier.subscribe(display);
        assertEquals(1, notifier.observerCount());
        notifier.unsubscribe(display);
        assertEquals(0, notifier.observerCount());
    }

    @Test
    @DisplayName("28. [Observer] Null observer is ignored gracefully")
    void testObserverNullIgnored() {
        assertDoesNotThrow(() -> notifier.subscribe(null));
        assertEquals(0, notifier.observerCount());
    }

    @Test
    @DisplayName("29. [Observer] Order notification carries correct order data")
    void testObserverOrderData() {
        notifier.subscribe(display);
        Order order = new Order(customer, OrderType.BULK);
        order.addDish(pizza);
        notifier.notifyKitchen(order);

        Order received = display.getReceivedOrders().get(0);
        assertEquals(customer, received.getCustomer());
        assertEquals(OrderType.BULK, received.getType());
        assertTrue(received.containsDish(pizza));
    }

    @Test
    @DisplayName("30. [Integration] Full flow: menu → order → factory → DB → kitchen")
    void testFullIntegrationFlow() {
        // Setup menu
        menu.addDish(pizza);
        menu.addDish(burger);
        assertTrue(menu.containsDish(pizza));

        notifier.subscribe(display);

        Order order = OrderFactory.createRegularOrder(customer, menu.getDishes());
        assertEquals(2, order.getDishes().size());

        OrderDatabase db = OrderDatabase.getInstance();
        db.saveOrder(order);
        assertTrue(db.containsOrder(order));

        notifier.notifyKitchen(order);
        assertTrue(display.hasReceived(order));

        assertEquals(270.0, order.getTotalPrice(), 0.001);
    }
}
