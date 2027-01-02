package simulation;

import cart.Cart;
import cart.CartItem;
import exception.InsufficientStockException;
import order.*;
import product.*;

import java.math.BigDecimal;

public class OrderSimulation {
    public static void main(String[] args) throws InterruptedException {

        //Komputer
        Product computer = new Product(1, "Komputer", new BigDecimal("5000"), 10, ProductType.COMPUTER);



        //Zarządzanie produktami
        ProductManager productManager = new ProductManager();
        productManager.addProduct(computer);

        //Obsługa zamówień
        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();
        OrderRepository orderRepository = new OrderRepository();
        OrderProcessor orderProcessor = new OrderProcessor(productManager, invoiceGenerator, orderRepository);

      //  System.out.println("Liczba zapisanych zamówień: " + orderRepository.getAllOrders().size());

        Customer customer1 = new Customer("Adam", "Zdyniuk", "adam@gov.pl", "Bargłów");
        Customer customer2 = new Customer("Lilia", "Blyat", "lila@vodka.pl", "Urzikstan");

        Cart cart1 = new Cart();
        Cart cart2 = new Cart();

        CartItem cartItem1 = new CartItem(computer, 7);
        CartItem cartItem2 = new CartItem(computer, 6);

        cart1.addItem(cartItem1);
        cart2.addItem(cartItem2);

        Order order1 = cart1.placeOrder(customer1);
        Order order2 = cart2.placeOrder(customer2);

        Runnable task1 = () -> {
            try {
                orderProcessor.processOrder(order1);
            }catch (InsufficientStockException e){
                System.out.println( customer1.firstName() +": " + e.getMessage());
            }
        };

        Runnable task2 = () -> {
            try {
                orderProcessor.processOrder(order2);
            }catch (InsufficientStockException e){
                System.out.println( customer2.firstName() +": " + e.getMessage());
            }
        };

        Thread thread1 = new Thread(task1);
        Thread thread2 = new Thread(task2);

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println(computer.getQuantity());
        System.out.println(orderRepository.getAllOrders().size());

    }
}
