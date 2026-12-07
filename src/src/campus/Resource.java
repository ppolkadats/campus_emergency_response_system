package campus;

public class Resource {

    private int id;
    private String name;
    private int totalQuantity;
    private int availableQuantity;

    public Resource(int id, String name, int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException(
                "Quantity cannot be negative."
            );
        }

        this.id = id;
        this.name = name;
        this.totalQuantity = quantity;
        this.availableQuantity = quantity;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getTotalQuantity() {
        return totalQuantity;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public boolean reserve(int quantity) {
        if (quantity <= 0 || quantity > availableQuantity) {
            return false;
        }

        availableQuantity -= quantity;
        return true;
    }

    public boolean release(int quantity) {
        if (quantity <= 0 ||
            quantity > totalQuantity - availableQuantity) {
            return false;
        }

        availableQuantity += quantity;
        return true;
    }
}
