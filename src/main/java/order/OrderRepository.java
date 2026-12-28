package order;

import java.util.ArrayList;
import java.util.List;

public class OrderRepository {
    private final List<Order> orders = new ArrayList<>();

    public List<Order> getAllOrder(){
        return List.copyOf(orders);
    }

    public void saveOrder(Order order){
        orders.add(order);
    }
}
