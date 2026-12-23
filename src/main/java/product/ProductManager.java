package product;

import exception.ProductNotFoundException;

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
        Product product = products.get(id);

        if (product == null){
            throw new ProductNotFoundException("Nie ma takiego ID: " + id);
        }

        return product;
    }

    public Collection<Product> getAllProducts(){
        return products.values();
    }
}
