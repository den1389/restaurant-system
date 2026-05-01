package restaurant.model;

public class Dish {
    private final String name;
    private final double price;

    public Dish(String name, double price) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name cannot be empty");
        if (price < 0)
            throw new IllegalArgumentException("Price cannot be negative");
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " (" + price + " UAH)";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Dish d))
            return false;
        return name.equals(d.name) && Double.compare(price, d.price) == 0;
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
