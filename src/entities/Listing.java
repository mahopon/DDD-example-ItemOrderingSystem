package entities;

import entities.value.ListingName;
import entities.value.ListingStock;

import java.time.Instant;
import java.util.UUID;

public class Listing {
    private UUID id;
    private UUID storeId;
    private ListingName name;
    private ListingStock stock;
    private Instant activatedAt;
    private Instant createdAt;
    private Instant modifiedAt;

    @Override
    public String toString() {
        return "Listing{" +
                "id=" + id +
                ", storeId=" + storeId +
                ", name=" + name +
                ", stock=" + stock +
                ", activatedAt=" + activatedAt +
                ", createdAt=" + createdAt +
                ", modifiedAt=" + modifiedAt +
                '}';
    }
}
