package entities.value;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public record CartSnapshot(UUID userId, Map<UUID, CartItemQuantity> lineItems) {
    public CartSnapshot {
        Objects.requireNonNull(userId);
        Objects.requireNonNull(lineItems);

        if (lineItems.isEmpty()) throw new IllegalArgumentException("Size of line items cannot be 0");
    }
}
