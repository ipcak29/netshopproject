package product;

import java.util.Set;

import static product.ConfigurationType.*;

public enum ProductType {
    COMPUTER(CPU, GPU, RAM, STORAGE, MOTHERBOARD, POWER_SUPPLY, COOLING, CASE),
    SMARTPHONE(COLOR, BATTERY, ACCESSORY, STORAGE),
    ELECTRONICS();

    private final Set<ConfigurationType> allowedConfigurations;

    ProductType(ConfigurationType... allowedConfigurations) {
        this.allowedConfigurations = Set.of(allowedConfigurations);
    }

    public boolean isConfigurationAllowed(ConfigurationType type) {
        return allowedConfigurations.contains(type);
    }
}