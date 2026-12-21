package cart;

import product.Configuration;
import product.ConfigurationType;
import product.Product;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CartItem {
    private final Product product;
    private int quantity;

    private final List<Configuration> selectedConfigurations = new ArrayList<>();

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public List<Configuration> getSelectedConfigurations() {
        return selectedConfigurations;
    }

    public boolean selectConfiguration(Configuration configuration) {
        if (selectedConfigurations.contains(configuration)) {
            return false;
        }

        for (Configuration selected : selectedConfigurations) {
            if (selected.type() == configuration.type() && configuration.type() != ConfigurationType.ACCESSORY) {
                return false;
            }
        }

        if (product.getAvailableConfigurations().contains(configuration)) {
            selectedConfigurations.add(configuration);
            return true;
        }
        return false;
    }

    public BigDecimal calculateTotalPrice() {
        BigDecimal totalPrice = product.getBasePrice();

        for (Configuration configuration : selectedConfigurations) {
            totalPrice = totalPrice.add(configuration.price());
        }
        return totalPrice.multiply(BigDecimal.valueOf(quantity));
    }
}