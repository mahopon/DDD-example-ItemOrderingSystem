package entities.value;

public record ListingPrice(long price) {
    public ListingPrice {
        if (price < 1) throw new IllegalArgumentException("Price must be 1 cent or more");
    }
}
