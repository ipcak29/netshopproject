import cart.Cart;
import cart.CartItem;
import order.Order;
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

//// testing creating products and configurations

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

        //skladanie zamowienia
        Order order = cart.placeOrder();
        System.out.println("Liczba pozycji w zamówieniu: " + order.getItems().size());
        System.out.println("Liczba pozycji w koszyku: " + cart.getItems().size());
        System.out.println("Wartość koszyka po zamówieniu: " + cart.calculateCartTotal());
    }
}