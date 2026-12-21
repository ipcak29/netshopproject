package ui;

import cart.Cart;
import cart.CartItem;
import order.OrderProcessor;
import product.Configuration;
import product.Product;
import product.ProductManager;
import java.util.Collection;
import java.util.List;
import java.util.Scanner;

public class CommandInterface {
    private final ProductManager productManager;
    private final OrderProcessor orderProcessor;
    private final Cart cart = new Cart();
    private final Scanner scanner = new Scanner(System.in);

    public CommandInterface(OrderProcessor orderProcessor, ProductManager productManager) {
        this.orderProcessor = orderProcessor;
        this.productManager = productManager;
    }

    public void start(){
        while(true){
            displayMenu();
            int choice = scanner.nextInt();

            switch (choice){
                case 1 -> displayProducts();
                case 2 -> System.out.println("Dodawanie do koszyka");
                case 3 -> cart.displayCart();
                case 4 -> System.out.println("Składanie zamówienia");
                case 0 -> {
                    return;
                }
                default -> System.out.println("Nieprawidłowa opcja");
            }
        }
    }

    private void displayMenu() {
        System.out.println("""
                ***SKLEP INTERNETOWY***
                
                1. Wyświetl dostępne produkty
                2. Dodaj produkt do koszyka
                3. Wyświetl koszyk
                4. Złóż zamówienie
                0. Zakończ program
                """);

        System.out.print("Wybierz opcję: ");
    }


    private void displayProducts(){
        Collection<Product> allProducts = productManager.getAllProducts();

        for (Product product : allProducts){
            System.out.printf("ID: %d | %s | Cena: %s zł | Dostępność: %d szt.%n",
                    product.getId(), product.getName(), product.getBasePrice(), product.getQuantity());
        }
    }

    private void addToCart(){
        displayProducts();

        System.out.println("Podaj id produktu");
        long productId = scanner.nextLong();

        Product product = productManager.getProductById(productId);

        if (product == null){
            System.out.println("Produkt o danym ID nie istnieje");
            return;
        }

        System.out.println("Podaj ilość sztuk");
        int quantity = scanner.nextInt();

        if (quantity <= 0 || quantity > product.getQuantity()){
            System.out.println("Błędna ilość lub niewystarczający stan magazynowy");
            return;
        }

        CartItem cartItem = new CartItem(product, quantity);
        configureProduct(cartItem);
        cart.addItem(cartItem);

        System.out.println("Dodano do koszyka");
    }

    private void configureProduct(CartItem cartItem){
        List<Configuration> availableConfigurations = cartItem.getProduct().getAvailableConfigurations();

        if (availableConfigurations.isEmpty()){
            return;
        }

        displayAvailableConfigurations(availableConfigurations);

        selectConfiguration(cartItem, availableConfigurations);
    }

    private static void displayAvailableConfigurations(List<Configuration> availableConfigurations) {
        System.out.println("Dostepne konfiguracje: ");
        for (int i = 0; i < availableConfigurations.size(); i++) {
            Configuration configuration = availableConfigurations.get(i);

            System.out.printf("%d. %s - %s - %s zł%n",
                    i + 1,
                    configuration.type(),
                    configuration.name(),
                    configuration.price()
            );
        }
        System.out.println("0. Zakończ konfigurację");
    }

    private void selectConfiguration(CartItem cartItem, List<Configuration> availableConfigurations) {
        while(true){
            System.out.println("Wybierz konfigurację: ");
            int choice = scanner.nextInt();

            if(choice == 0){
                break;
            } else if (choice < 1 || choice > availableConfigurations.size()) {
                System.out.println("Nie ma takiej konfiguracji");
                continue;
            }

            Configuration selectedConfiguration = availableConfigurations.get(choice - 1);
            cartItem.selectConfiguration(selectedConfiguration);

            System.out.println("Wybrano: " + selectedConfiguration.name());
        }
    }
}
