package order;

import java.util.ArrayList;
import java.util.List;

public class OrderRepository {
    private final List<Order> orders = new ArrayList<>();

    public synchronized List<Order> getAllOrders(){
        return List.copyOf(orders);
    }

    public synchronized void saveOrder(Order order){
        orders.add(order);
    }
}
