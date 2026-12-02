package entities.value;

public record OrderSubtotal(int subtotal) {
    public OrderSubtotal {
        if (subtotal <= 0) throw new IllegalArgumentException("Subtotal must be more than 0");
    }
}
