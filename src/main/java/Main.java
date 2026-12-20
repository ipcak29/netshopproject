import cart.Cart;
import cart.CartItem;
import order.Customer;
import order.InvoiceGenerator;
import order.Order;
import order.OrderProcessor;
import product.*;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        //Task1
        //Komputer
        Product computer = new Product(1, "Komputer", new BigDecimal("5000"), 10, ProductType.COMPUTER);
        Configuration gpu = new Configuration("Rtx 4060", new BigDecimal("2000"), ConfigurationType.GPU);

        computer.addConfiguration(gpu);

        //Smartfon
        Product smartphone = new Product(2, "Smartfon", new BigDecimal("1000"), 5, ProductType.SMARTPHONE);
        Configuration blackColor = new Configuration("Czarny", BigDecimal.ZERO, ConfigurationType.COLOR);
        Configuration blueColor = new Configuration("Niebieski", new BigDecimal("100"), ConfigurationType.COLOR);
        Configuration battery = new Configuration("5000mah", new BigDecimal("200"), ConfigurationType.BATTERY);
        Configuration phoneCase = new Configuration("Etui", new BigDecimal("50"), ConfigurationType.ACCESSORY);

        smartphone.addConfiguration(blackColor);
        smartphone.addConfiguration(blueColor);
        smartphone.addConfiguration(battery);
        smartphone.addConfiguration(phoneCase);

        //Myszka
        Product mouse = new Product(3, "Myszka", new BigDecimal("150"), 20, ProductType.ELECTRONICS);

        //Task2
        ProductManager productManager = new ProductManager();

        productManager.addProduct(computer);
        productManager.addProduct(smartphone);
        productManager.addProduct(mouse);

        //task3
        Cart cart = new Cart();
        Cart cart2 = new Cart();

        CartItem computerItem = new CartItem(computer, 2);
        CartItem mouseItem = new CartItem(mouse, 2);

        //task4
        computerItem.selectConfiguration(gpu);

        cart.addItem(computerItem);
        cart.addItem(mouseItem);

        cart.displayCart();

        System.out.println("Wartość koszyka: " + cart.calculateCartTotal() + " zł");
        System.out.println("Wartość drugiego koszyka: " + cart2.calculateCartTotal() + " zł");

        //task5
        Customer customer = new Customer("Jan", "Kowalski", "jan@example.com", "Warszawa, ul. Testowa 10");
        Order order = cart.placeOrder(customer);
        System.out.printf("Liczba pozycji w zamówieniu: %s%nLiczba pozycji w koszyku: %s%nWartość koszyka po zamówieniu: %s%n",
                order.getItems().size(),
                cart.getItems().size(),
                cart.calculateCartTotal());

        System.out.printf("DANE ZAMÓWIENIA%n Klient: %s %s%n Email: %s%n Adres: %s%n " +
                        "Liczba pozycji: %d%n Wartość zamówienia: %s zł%n",
                order.getCustomer().firstName(), order.getCustomer().lastName(),
                order.getCustomer().email(),
                order.getCustomer().address(),
                order.getItems().size(),
                order.getTotalAmount());

        //task6
        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();
        OrderProcessor orderProcessor = new OrderProcessor(productManager, invoiceGenerator);

        displayStock("Stan magazynowy przed zamówieniem:", productManager);

        orderProcessor.processOrder(order);

        displayStock("Stan magazynowy po zamówieniu:", productManager);

        CartItem gamingComputerItem = new CartItem(computer, 2);
        CartItem gamingMouseItem = new CartItem(mouse, 30);

        cart2.addItem(gamingComputerItem);
        cart2.addItem(gamingMouseItem);

        Order order2 = cart2.placeOrder(customer);

        displayStock("Stan magazynowy przed zamówieniem:", productManager);

        orderProcessor.processOrder(order2);

        displayStock("Stan magazynowy po zamówieniu:", productManager);

    }

    private static void displayStock(String message, ProductManager productManager) {
        System.out.println(message);
        System.out.printf("Komputer: %d%nMyszka: %d%n",
                productManager.getProductById(1).getQuantity(),
                productManager.getProductById(3).getQuantity());
    }
}