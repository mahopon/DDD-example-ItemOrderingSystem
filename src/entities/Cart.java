package entities;

import entities.value.CartItemQuantity;
import entities.value.CartSnapshot;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public class Cart {
    private final UUID user;
    private final Map<UUID, CartItemQuantity> cartLineItem; // Listing -> quantity
    private final Instant createdAt;
    private Instant modifiedAt;

    public Cart(UUID user, Map<UUID, CartItemQuantity> cartLineItem) {
        this.user = user;
        this.cartLineItem = cartLineItem;
        this.createdAt = Instant.now();
        this.modifiedAt = Instant.now();
    }

    public void addItem(UUID listingId, CartItemQuantity quantity) {
        Objects.requireNonNull(quantity);
        cartLineItem.merge(listingId, quantity, (a, b) -> new CartItemQuantity(a.quantity() + b.quantity()));
        modifiedAt = Instant.now();
    }

    public void removeItem(UUID listingId) {
        cartLineItem.remove(listingId);
        modifiedAt = Instant.now();
    }

    public void changeItemQuantity(UUID listingId, CartItemQuantity quantity) {
        Objects.requireNonNull(quantity);

        CartItemQuantity newQuantity = cartLineItem.merge(listingId, quantity, (a, b) -> new CartItemQuantity(a.quantity() - b.quantity()));
        if (newQuantity.quantity() == 0) {
            cartLineItem.remove(listingId);
            return;
        }

        cartLineItem.put(listingId, newQuantity);
        modifiedAt = Instant.now();
    }

    @Override
    public String toString() {
        return "Cart{" +
                "user=" + user +
                ", cartLineItem=" + cartLineItem +
                ", createdAt=" + createdAt +
                ", modifiedAt=" + modifiedAt +
                '}';
    }

    public CartSnapshot checkout() {
        CartSnapshot snapshot = new CartSnapshot(user, Map.copyOf(cartLineItem));

        cartLineItem.clear();
        modifiedAt = Instant.now();

        return snapshot;
    }
}
