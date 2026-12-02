package entities.value;

public record CartItemQuantity(int quantity) {
    public CartItemQuantity {
        if (quantity < 0) throw new IllegalArgumentException("Quantity cannot be less than 0");
    }
}
