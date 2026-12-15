package product;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class ProductManager {
    private final Map<Long, Product> products = new HashMap<>();

    public void addProduct(Product product){
        products.put(product.getId(), product);
    }

    public void removeProduct(long id){
        products.remove(id);
    }

    public void updateProduct(Product product){
        products.replace(product.getId(), product);
    }

    public Product getProductById(long id){
        return products.get(id);
    }

    public Collection<Product> getAllProducts(){
        return products.values();
    }
}
