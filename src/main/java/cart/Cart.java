package cart;

import exception.EmptyCartException;
import order.Customer;
import order.Order;
import product.Configuration;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Cart {
    private final List<CartItem> items = new ArrayList<>();

    public List<CartItem> getItems() {
        return items;
    }

    public void addItem(CartItem item) {
        items.add(item);
    }

    public void displayCart() {
        if(items.isEmpty()){
            System.out.println("Koszyk jest pusty!");
            return;
        }

        for (CartItem item : items) {
            System.out.printf("Produkt: %s%nIlość: %d%nCena bazowa: %s zł%n",
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getProduct().getBasePrice());

            displayConfigurations(item);
        }

        System.out.println("Wartość koszyka: " + calculateCartTotal() + " zł");
    }

    private void displayConfigurations(CartItem item) {
        for (Configuration configuration : item.getSelectedConfigurations()) {
            System.out.printf("%s: %s, Cena: %s zł%n",
                    configuration.type(),
                    configuration.name(),
                    configuration.price());
        }
    }

    public BigDecimal calculateCartTotal(){
        BigDecimal total = BigDecimal.ZERO;

        for (CartItem item : items){
            total = total.add(item.calculateTotalPrice());
        }
        return total;
    }

    public void clearCart(){
        items.clear();
    }

    public Order placeOrder(Customer customer){
        if (items.isEmpty()){
            throw new EmptyCartException("Koszyk w zamówieniu nie może być pusty!");
        }
        return new Order(items, customer, calculateCartTotal());
    }

    public int getProductQuantity(long productId){
        int quantity = 0;

        for (CartItem item : items){
            if (item.getProduct().getId() == productId){
                quantity += item.getQuantity();
            }
        }
        return quantity;
    }
}