import cart.Cart;
import cart.CartItem;
import product.*;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Product product = new Product(1, "Komputer", new BigDecimal("5000"), 10, ProductType.COMPUTER);
        Configuration configuration = new Configuration("Rtx 4060", new BigDecimal("2000"), ConfigurationType.GPU);
        product.addConfiguration(configuration);

        Product product2 = new Product(2, "Smartfon", new BigDecimal("1000"), 5, ProductType.SMARTPHONE);
        Configuration configuration2 = new Configuration("Czarny", new BigDecimal("0"), ConfigurationType.COLOR);
        Configuration configuration3 = new Configuration("Niebieski", new BigDecimal("100"), ConfigurationType.COLOR);
        Configuration configuration4 = new Configuration("5000mah", new BigDecimal("200"), ConfigurationType.BATTERY);
        Configuration configuration5 = new Configuration("Etui", new BigDecimal("50"), ConfigurationType.ACCESSORY);

        product2.addConfiguration(configuration2);
        product2.addConfiguration(configuration3);
        product2.addConfiguration(configuration4);
        product2.addConfiguration(configuration5);

        Product product3 = new Product(3, "Myszka", new BigDecimal("10"), 1, ProductType.ELECTRONICS);
//// testing creating products and configurations

        ProductManager productManager = new ProductManager();

        productManager.addProduct(product);
        productManager.addProduct(product2);
        productManager.addProduct(product3);

        for (Product item : productManager.getAllProducts()) {
            System.out.println(item.getName() + " - " + item.getBasePrice() + " zł ");
        }

        Product foundProduct = productManager.getProductById(2);
        System.out.println(foundProduct.getName());

        productManager.removeProduct(2);
        System.out.println(productManager.getProductById(2));

        Product updatedProduct = new Product(3, "Mysz gamingowa", new BigDecimal("150"), 20, ProductType.ELECTRONICS);
        productManager.updateProduct(updatedProduct);
        Product foundUpdatedProduct = productManager.getProductById(3);
        System.out.println(foundUpdatedProduct.getName() + " "
                + foundUpdatedProduct.getBasePrice() + " "
                + foundUpdatedProduct.getQuantity());
        //// testing productManager and methods

        CartItem cartItem = new CartItem(product, 2);

        System.out.println(cartItem.getProduct().getName());
        System.out.println(cartItem.getQuantity());
        System.out.println(cartItem.getSelectedConfigurations());

        Cart cart = new Cart();
        Cart cart2 = new Cart();

        cartItem.selectConfiguration(configuration);
        cartItem.selectConfiguration(configuration2);
        cart.addItem(cartItem);
        System.out.println(cart.getItems().size());
        System.out.println(cart2.getItems().size());
        //// testing Cart and CartItem

        System.out.println(cartItem.getSelectedConfigurations());
        System.out.println(cartItem.getSelectedConfigurations().size());
        cart.displayCart();

    }
}