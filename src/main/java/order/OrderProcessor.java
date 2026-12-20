package order;

import cart.CartItem;
import product.Product;
import product.ProductManager;

import java.util.HashMap;
import java.util.Map;

public class OrderProcessor {
    private final ProductManager productManager;
    private final InvoiceGenerator invoiceGenerator;

    public OrderProcessor(ProductManager productManager, InvoiceGenerator invoiceGenerator) {
        this.productManager = productManager;
        this.invoiceGenerator = invoiceGenerator;
    }

    private boolean isProductAvailable(long productId, int requestedQuantity) {
        Product product = productManager.getProductById(productId);
        return product != null && product.getQuantity() >= requestedQuantity;
    }

    private void updateStock(Map<Long, Integer> requestedQuantities) {
        for (Map.Entry<Long, Integer> entry : requestedQuantities.entrySet()){
            Product product = productManager.getProductById(entry.getKey());
            product.decreaseQuantity(entry.getValue());
        }
    }

    public void processOrder(Order order) {
        Map<Long, Integer> requestedQuantities = new HashMap<>();

        for (CartItem item : order.getItems()) {
            long productId = item.getProduct().getId();
            int currentQuantity = requestedQuantities.getOrDefault(productId, 0);
            requestedQuantities.put(productId, item.getQuantity() + currentQuantity);

            if (!isProductAvailable(productId, requestedQuantities.get(productId))) {
                System.out.println("Produkt jest niedostępny: " + item.getProduct().getName());
                return;
            }
        }

        updateStock(requestedQuantities);

        String invoice = invoiceGenerator.generateInvoice(order);
        System.out.println(invoice);
    }
}