package ui;

import cart.Cart;
import cart.CartItem;
import exception.EmptyCartException;
import exception.InsufficientStockException;
import exception.ProductNotFoundException;
import order.Customer;
import order.Order;
import order.OrderProcessor;
import product.Product;
import product.ProductManager;

import java.util.Collection;
import java.util.InputMismatchException;
import java.util.Scanner;

public class CommandInterface {
    private final ProductManager productManager;
    private final OrderProcessor orderProcessor;
    private final Cart cart = new Cart();
    private final Scanner scanner = new Scanner(System.in);
    private final ProductConfigurator productConfigurator;

    public CommandInterface(OrderProcessor orderProcessor, ProductManager productManager) {
        this.orderProcessor = orderProcessor;
        this.productManager = productManager;
        this.productConfigurator = new ProductConfigurator(scanner);
    }

    public void start() {
        while (true) {
            displayMenu();
            try {
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1 -> displayProducts();
                    case 2 -> addToCart();
                    case 3 -> cart.displayCart();
                    case 4 -> placeOrder();
                    case 0 -> {
                        return;
                    }
                    default -> System.out.println("Nieprawidłowa opcja");
                }
            } catch (InputMismatchException e) {
                System.out.println("Podaj poprawną liczbę!");
                scanner.nextLine();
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


    private void displayProducts() {
        Collection<Product> allProducts = productManager.getAllProducts();

        for (Product product : allProducts) {
            System.out.printf("ID: %d | %s | Cena: %s zł | Dostępność: %d szt.%n",
                    product.getId(), product.getName(), product.getBasePrice(), product.getQuantity());
        }
    }

    private Product chooseProduct() {
        System.out.println("Podaj id produktu");
        long productId = scanner.nextLong();

        try {
            return productManager.getProductById(productId);

        } catch (ProductNotFoundException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    private Integer chooseQuantity(Product product) {
        System.out.println("Podaj ilość sztuk");
        int quantity = scanner.nextInt();

        int quantityInCart = cart.getProductQuantity(product.getId());

        if (quantity <= 0 || quantity + quantityInCart > product.getQuantity()) {
            System.out.println("Błędna ilość lub niewystarczający stan magazynowy");
            return null;
        }
        return quantity;
    }

    private void addToCart() {
        displayProducts();

        Product product = chooseProduct();
        if (product == null) return;

        Integer quantity = chooseQuantity(product);
        if (quantity == null) return;

        CartItem cartItem = new CartItem(product, quantity);
        productConfigurator.configureProduct(cartItem);
        cart.addItem(cartItem);

        System.out.println("Dodano do koszyka");
    }

    private Customer readCustomerData() {
        scanner.nextLine();

        System.out.print("Podaj imię: ");
        String firstName = scanner.nextLine();
        System.out.print("Podaj nazwisko: ");
        String lastName = scanner.nextLine();
        System.out.print("Podaj email: ");
        String email = scanner.nextLine();
        System.out.print("Podaj adres: ");
        String address = scanner.nextLine();

        return new Customer(firstName, lastName, email, address);
    }

    private void placeOrder() {
        if (cart.getItems().isEmpty()) {
            System.out.println("Koszyk jest pusty!");
            return;
        }
        try {
            Customer customer = readCustomerData();
            Order order = cart.placeOrder(customer);
            orderProcessor.processOrder(order);
            cart.clearCart();

        } catch (InsufficientStockException | EmptyCartException| ProductNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
