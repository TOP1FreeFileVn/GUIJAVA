package model.service;

import model.entity.Product;
import java.util.List;
import java.util.Map;

public interface IProductService {
    List<Product> getAllProducts();
    void addProduct(Product p) throws IllegalArgumentException;
    void updateProduct(Product p) throws IllegalArgumentException;
    void deleteProduct(String maSP);
    int getLowStockCount();
    void processCheckout(Map<String, Integer> cartItems) throws Exception;
}