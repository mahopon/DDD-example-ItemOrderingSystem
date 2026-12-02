package entities;

import entities.value.CartSnapshot;
import entities.value.OrderStatus;
import entities.value.OrderPricing;

import java.time.Instant;
import java.util.UUID;

public class Order {
    private final UUID id;
    private final CartSnapshot cart;
    private OrderStatus status;
    private final OrderPricing pricing;
    private final Instant createdAt;
    private Instant modifiedAt;

    public Order(CartSnapshot cart, OrderPricing pricing) {
        this.cart = cart;
        this.pricing = pricing;

        this.id = UUID.randomUUID();
        this.status = OrderStatus.UNPAID;
        this.createdAt = Instant.now();
        this.modifiedAt = Instant.now();
    }

    public void pay() {
        if (status != OrderStatus.UNPAID) throw new IllegalStateException("Invalid action");
        status = OrderStatus.TO_SHIP;
        modifiedAt = Instant.now();
    }

    public void ship() {
        if (status != OrderStatus.TO_SHIP) throw new IllegalStateException("Invalid action");
        status = OrderStatus.TO_SORTING;
        modifiedAt = Instant.now();
    }

    public void startDelivery() {
        if (status != OrderStatus.TO_SORTING) throw new IllegalStateException("Invalid action");
        status = OrderStatus.DELIVERING;
        modifiedAt = Instant.now();
    }

    public void completeDelivery() {
        if (status != OrderStatus.DELIVERING) throw new IllegalStateException("Invalid action");
        status = OrderStatus.DELIVERED;
        modifiedAt = Instant.now();
    }
}
