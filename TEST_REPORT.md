# Звіт про тестування — Restaurant Order System


Всього тестів  30 
 Пройдено  30 
 Провалено  0 
 Покриття частин  Частина 1  / Частина 2  / Частина 3  



## Частина 1 — Базові об'єкти та взаємодії (тести 1–10)

| # | Тест | Клас | Результат |
|---|---|---|---|
| 1 | Can create a Dish with valid name and price | Dish | PASS |
| 2 | Dish throws on blank name | Dish | PASS |
| 3 | Dish throws on negative price | Dish | PASS |
| 4 | Can create Customer with name and contact | Customer | PASS |
| 5 | Customer throws on blank name | Customer | PASS |
| 6 | Can add Dish to Menu and contains it | Menu | PASS |
| 7 | Menu isEmpty returns true when empty | Menu | PASS |
| 8 | Can add multiple dishes to Menu | Menu | PASS |
| 9 | Can remove a Dish from Menu | Menu | PASS |
| 10 | Can create Order and associate with Customer | Order | PASS |

---

## Частина 2 — TDD функціональні сценарії (тести 11–18)

| # | Тест | Клас | Результат |
|---|---|---|---|
| 11 | Can add Dish to Order and retrieve it | Order | PASS |
| 12 | Order total price is sum of dish prices | Order | PASS |
| 13 | Order with no dishes has zero total | Order | PASS |
| 14 | Order throws when customer is null | Order | PASS |
| 15 | KitchenNotifier notifies subscribed display on new order | KitchenNotifier | PASS |
| 16 | KitchenNotifier does NOT notify after unsubscribe | KitchenNotifier | PASS |
| 17 | Empty menu reports isEmpty correctly | Menu | PASS |
| 18 | Order getDishes returns unmodifiable list | Order | PASS |

---

## Частина 3 — Шаблони проектування (тести 19–30)

### Singleton (OrderDatabase)

| # | Тест | Результат |
|---|---|---|
| 19 | Two getInstance() calls return same object | PASS |
| 20 | Order saved in one reference is visible via other | PASS |
| 21 | Throws on null order save | PASS |

### Factory (OrderFactory)

| # | Тест | Результат |
|---|---|---|
| 22 | Creates REGULAR order with correct type | PASS |
| 23 | Creates BULK order with correct type | PASS |
| 24 | Bulk order with empty dishes throws | PASS |
| 25 | Generic createOrder dispatches by type | PASS |

### Observer (KitchenNotifier + KitchenDisplay)

| # | Тест | Результат |
|---|---|---|
| 26 | Multiple observers all receive notification | PASS |
| 27 | Observer count reflects subscribe/unsubscribe | PASS |
| 28 | Null observer is ignored gracefully | PASS |
| 29 | Order notification carries correct order data | PASS |

### Інтеграційний тест

| # | Тест | Результат |
|---|---|---|
| 30 | Full flow: menu → order → factory → DB → kitchen | PASS |

---

## Застосовані принципи SOLID

### S — Single Responsibility Principle
- `Dish` — лише дані страви
- `Customer` — лише дані клієнта
- `Menu` — лише каталог страв
- `Order` — лише дані замовлення
- `KitchenNotifier` — лише диспетчеризація сповіщень

### O — Open/Closed Principle
- `KitchenObserver` — нові типи спостерігачів додаються без зміни `KitchenNotifier`
- `OrderFactory` — нові типи замовлень додаються новим `case` у switch, не змінюючи логіку
- `Menu` — фільтрація/сортування можуть бути додані зовнішніми класами

### D — Dependency Inversion Principle
- `KitchenNotifier` залежить від інтерфейсу `KitchenObserver`, а не від конкретного `KitchenDisplay`
- Це дозволяє додавати будь-яку кількість конкретних спостерігачів (email, SMS, дисплей)

---

## Структура проекту

```
restaurant/
├── pom.xml
└── src/
    ├── main/java/restaurant/
    │   ├── model/
    │   │   ├── Dish.java
    │   │   ├── Customer.java
    │   │   ├── Order.java
    │   │   └── OrderType.java
    │   ├── menu/
    │   │   └── Menu.java
    │   ├── notification/
    │   │   ├── KitchenObserver.java   ← interface (DIP)
    │   │   ├── KitchenNotifier.java   ← Observer subject
    │   │   └── KitchenDisplay.java    ← Observer implementation
    │   └── pattern/
    │       ├── singleton/
    │       │   └── OrderDatabase.java  ← Singleton
    │       └── factory/
    │           └── OrderFactory.java   ← Factory
    └── test/java/restaurant/
        └── RestaurantSystemTest.java   ← 30 unit tests
```

---

## Запуск тестів

```bash
cd restaurant
mvn test
```

Очікуваний вивід Maven Surefire:
```
[INFO] Tests run: 30, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```
