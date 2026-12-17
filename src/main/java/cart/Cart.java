package cart;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private final List<CartItem> items = new ArrayList<>();

    public List<CartItem> getItems() {
        return items;
    }

    public void addItem(CartItem item){
        items.add(item);
    }

    public void displayCart(){
        for (CartItem item : items){
            System.out.printf(" Produkt:%s%n Ilość:%d%n Cena bazowa:%s%n",item.getProduct().getName(),
                    item.getQuantity(),
                    item.getProduct().getBasePrice());
        }
    }
}