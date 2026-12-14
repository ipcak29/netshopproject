package product;

import java.math.BigDecimal;

public record Configuration(String name, BigDecimal price, ConfigurationType type) {

}