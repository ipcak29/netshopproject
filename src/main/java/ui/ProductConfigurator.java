package ui;

import cart.CartItem;
import product.Configuration;

import java.util.List;
import java.util.Scanner;

public class ProductConfigurator {
    private final Scanner scanner;

    public ProductConfigurator(Scanner scanner) {
        this.scanner = scanner;
    }

    public void configureProduct(CartItem cartItem) {
        List<Configuration> availableConfigurations = cartItem.getProduct().getAvailableConfigurations();

        if (availableConfigurations.isEmpty()) {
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
        while (true) {
            System.out.println("Wybierz konfigurację: ");
            int choice = scanner.nextInt();

            if (choice == 0) {
                break;
            } else if (choice < 1 || choice > availableConfigurations.size()) {
                System.out.println("Nie ma takiej konfiguracji");
                continue;
            }

            Configuration selectedConfiguration = availableConfigurations.get(choice - 1);
            cartItem.selectConfiguration(selectedConfiguration);

            if (cartItem.selectConfiguration(selectedConfiguration)){
            System.out.println("Wybrano: " + selectedConfiguration.name());
            }else {
                System.out.println("Nie można dodać tej konfiguracji");
            }
        }
    }
}
