package org.example;

import java.util.Objects;

public class OrderItem {
    private final Money price;
    private final ItemType type;
    public OrderItem(Money price, ItemType type) {
        this.price = price;
        this.type = type;
    }
    public Money getPrice() {
        return price;
    }
    public ItemType getType() {
        return type;
    }
    @Override
    public String toString() {
        return "Item " + type.name() + " with a price of " + price.getAmount();
    }
    @Override
    public boolean equals(Object o) {
        return o instanceof OrderItem
                && this.price.equals(((OrderItem) o).price)
                && this.type.equals(((OrderItem) o).type);
    }
    @Override
    public int hashCode() {
        return Objects.hash(price, type);
    }
}
