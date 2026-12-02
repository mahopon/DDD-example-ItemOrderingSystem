package entities;

import entities.value.ListingName;
import entities.value.ListingPrice;
import entities.value.ListingStock;

import java.time.Instant;
import java.util.UUID;

public class Listing {
    private final UUID id;
    private final UUID storeId;
    private ListingName name;
    private ListingStock stock;
    private ListingPrice price;
    private final Instant createdAt;
    private Instant modifiedAt;

    public Listing(UUID storeId, ListingName name, ListingStock stock, ListingPrice price) {
        this.storeId = storeId;
        this.name = name;
        this.stock = stock;
        this.price = price;

        this.id = UUID.randomUUID();
        this.createdAt = Instant.now();
        this.modifiedAt = Instant.now();
    }

    public void purchase() {
        if (stock.stock() == 0) throw new IllegalStateException("Insufficient stock");
        stock = new ListingStock(stock.stock() - 1);
        this.modifiedAt = Instant.now();
    }

    public void addStock(int amt) {
        stock = new ListingStock(stock.stock() + amt);
        this.modifiedAt = Instant.now();
    }

    public void removeStock(int amt) {
        stock = new ListingStock(stock.stock() - amt);
        this.modifiedAt = Instant.now();
    }

    public void setStock(int amt) {
        stock = new ListingStock(amt);
        this.modifiedAt = Instant.now();
    }

    public void changePrice(int newPrice) {
        price = new ListingPrice(newPrice);
        this.modifiedAt = Instant.now();
    }

    @Override
    public String toString() {
        return "Listing{" +
                "id=" + id +
                ", storeId=" + storeId +
                ", name=" + name +
                ", stock=" + stock +
                ", price=" + price +
                ", createdAt=" + createdAt +
                ", modifiedAt=" + modifiedAt +
                '}';
    }
}
