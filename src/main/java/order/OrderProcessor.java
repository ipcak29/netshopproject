package order;

import cart.CartItem;
import product.Product;
import product.ProductManager;

public class OrderProcessor {
    private final ProductManager productManager;

    public OrderProcessor(ProductManager productManager) {
        this.productManager = productManager;
    }

    private boolean isProductAvailable(CartItem item){
        Product product = productManager.getProductById(item.getProduct().getId());
        return product != null && product.getQuantity() >= item.getQuantity();
    }
}
