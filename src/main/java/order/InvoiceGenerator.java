package order;

import cart.CartItem;
import product.Configuration;
import java.time.format.DateTimeFormatter;

public class InvoiceGenerator {
    public String generateInvoice(Order order){
        Customer customer = order.getCustomer();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

        StringBuilder invoice = new StringBuilder();
        invoice.append("FAKTURA\n");
        invoice.append("Data zamówienia: ").append(order.getOrderDate().format(formatter)).append("\n");
        invoice.append("Imię: ").append(customer.firstName()).append("\n");
        invoice.append("Nazwisko: ").append(customer.lastName()).append("\n");
        invoice.append("Email: ").append(customer.email()).append("\n");
        invoice.append("Adres: ").append(customer.address()).append("\n");
        invoice.append("\nZamówione produkty:\n");

        for (CartItem item : order.getItems()){
            invoice.append("\nProdukt: ").append(item.getProduct().getName()).append("\n");
            invoice.append("Ilość: ").append(item.getQuantity()).append("\n");
            appendConfigurations(invoice, item);
            invoice.append("Wartość: ").append(item.calculateTotalPrice()).append(" zł\n");
        }

        invoice.append("\n");
        invoice.append("Do zapłaty: ").append(order.getTotalAmount()).append(" zł\n");

        return invoice.toString();
    }

    private void appendConfigurations(StringBuilder invoice, CartItem item){
        for (Configuration configuration : item.getSelectedConfigurations()){
            invoice.append("Typ: ").append(configuration.type()).append("\n");
            invoice.append("Nazwa konfiguracji: ").append(configuration.name()).append("\n");
            invoice.append("Cena konfiguracji: ").append(configuration.price()).append(" zł\n");
        }
    }
}
