package order;

import cart.CartItem;

import java.util.List;

public class Order {
    private final List<CartItem> items;

    public Order(List<CartItem> items) {
        this.items = List.copyOf(items);
    }

    public List<CartItem> getItems() {
        return items;
    }
}