package model.repository;

import model.entity.Product;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository implements IProductRepository {
    private final List<Product> products = new ArrayList<>();

    public ProductRepository() {
        products.add(new Product("SP01", "iPhone 15", 10, 20000000));
        products.add(new Product("SP02", "Laptop Dell XPS 13", 5, 35000000));
        products.add(new Product("SP03", "AirPods Pro", 20, 5000000));
        products.add(new Product("SP04", "Bàn phím Logitech", 15, 2500000));
    }

    @Override public List<Product> getAll() { return new ArrayList<>(products); }

    @Override
    public Product findByMaSP(String maSP) {
        return products.stream().filter(p -> p.getMaSP().equals(maSP)).findFirst().orElse(null);
    }

    @Override public void add(Product p) { products.add(p); }

    @Override
    public void update(Product p) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getMaSP().equals(p.getMaSP())) {
                products.set(i, p); return;
            }
        }
    }

    @Override public void delete(String maSP) { products.removeIf(p -> p.getMaSP().equals(maSP)); }
}