package model.repository;

import model.entity.Product;
import java.util.List;

public interface IProductRepository {
    List<Product> getAll();
    Product findByMaSP(String maSP);
    void add(Product p);
    void update(Product p);
    void delete(String maSP);
}