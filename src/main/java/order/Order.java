package order;

import cart.CartItem;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class Order {
    private final List<CartItem> items;
    private final Customer customer;
    private final BigDecimal totalAmount;
    private final LocalDateTime orderDate;

    public Order(List<CartItem> items, Customer customer, BigDecimal totalAmount) {
        this.items = List.copyOf(items);
        this.customer = customer;
        this.totalAmount = totalAmount;
        this.orderDate = LocalDateTime.now();
    }

    public List<CartItem> getItems() {
        return items;
    }

    public Customer getCustomer() {
        return customer;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }
}