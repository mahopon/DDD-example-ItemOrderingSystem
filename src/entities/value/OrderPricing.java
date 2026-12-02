package entities.value;

import java.util.Objects;

public record OrderPricing(OrderSubtotal subtotal, OrderDiscount discount, OrderTax tax, OrderTotal total) {
    public OrderPricing {
        Objects.requireNonNull(subtotal);
        Objects.requireNonNull(discount);
        Objects.requireNonNull(tax);
        Objects.requireNonNull(total);
    }
}
