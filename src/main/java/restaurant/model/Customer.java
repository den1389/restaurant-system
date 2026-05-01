package restaurant.model;

public class Customer {
    private final String name;
    private final String contactInfo;

    public Customer(String name, String contactInfo) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Customer name required");
        this.name = name;
        this.contactInfo = contactInfo;
    }

    public String getName() {
        return name;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    @Override
    public String toString() {
        return "Customer{" + name + "}";
    }
}
