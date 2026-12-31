package product;

import exception.InsufficientStockException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Product {
    private final long id;
    private final String name;
    private final BigDecimal basePrice;
    private int quantity;
    private final ProductType productType;
    private final List<Configuration> availableConfigurations = new ArrayList<>();

    public Product(long id, String name, BigDecimal basePrice, int quantity, ProductType productType) {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
        this.quantity = quantity;
        this.productType = productType;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public ProductType getProductType() {
        return productType;
    }

    public List<Configuration> getAvailableConfigurations() {
        return availableConfigurations;
    }

    public void addConfiguration(Configuration... configurations) {
        for (Configuration configuration : configurations) {
            if (productType.isConfigurationAllowed(configuration.type())) {
                availableConfigurations.add(configuration);
            }
        }
    }

    public void decreaseQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Liczba sztuk musi być większa od zera!");
        }

        if (amount > quantity) {
            throw new InsufficientStockException("Niewystarczająca ilość w magazynie: " + name);
        }

        quantity -= amount;
    }
}