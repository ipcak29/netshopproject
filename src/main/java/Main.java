
import order.InvoiceGenerator;
import order.OrderProcessor;
import order.OrderRepository;
import product.*;
import ui.CommandInterface;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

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

        smartphone.addConfiguration(blackColor, blueColor, battery, phoneCase);
//        smartphone.addConfiguration(blueColor);
//        smartphone.addConfiguration(battery);
//        smartphone.addConfiguration(phoneCase);

        //Myszka
        Product mouse = new Product(3, "Myszka", new BigDecimal("150"), 20, ProductType.ELECTRONICS);

        //Zarządzanie produktami
        ProductManager productManager = new ProductManager();

        productManager.addProduct(computer);
        productManager.addProduct(smartphone);
        productManager.addProduct(mouse);

        //Obsługa zamówień
        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();
        OrderRepository orderRepository = new OrderRepository();
        OrderProcessor orderProcessor = new OrderProcessor(productManager, invoiceGenerator, orderRepository);

        //Uruchomienie sklepu
        CommandInterface commandInterface = new CommandInterface(orderProcessor, productManager);
        commandInterface.start();

        System.out.println("Liczba zapisanych zamówień: " + orderRepository.getAllOrders().size());
    }
}