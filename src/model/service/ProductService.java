package model.service;

import model.entity.Product;
import model.repository.IProductRepository;
import model.repository.ProductRepository;

import java.util.List;
import java.util.Map;

public class ProductService implements IProductService {
    private final IProductRepository repo;

    public ProductService() {
        this.repo = new ProductRepository();
    }

    @Override
    public List<Product> getAllProducts() { return repo.getAll(); }

    @Override
    public void addProduct(Product p) throws IllegalArgumentException {
        if (p.getMaSP().isEmpty() || p.getTenSP().isEmpty())
            throw new IllegalArgumentException("Mã và tên không được để trống!");
        if (p.getGiaBan() < 0 || p.getSoLuong() < 0)
            throw new IllegalArgumentException("Giá bán và số lượng không được âm!");
        if (repo.findByMaSP(p.getMaSP()) != null)
            throw new IllegalArgumentException("Mã sản phẩm đã tồn tại!");
        repo.add(p);
    }

    @Override
    public void updateProduct(Product p) throws IllegalArgumentException {
        if (p.getMaSP().isEmpty()) throw new IllegalArgumentException("Mã không được trống!");
        if (p.getGiaBan() < 0 || p.getSoLuong() < 0)
            throw new IllegalArgumentException("Giá và số lượng không được âm!");
        if (repo.findByMaSP(p.getMaSP()) == null)
            throw new IllegalArgumentException("Không tìm thấy sản phẩm!");
        repo.update(p);
    }

    @Override
    public void deleteProduct(String maSP) { repo.delete(maSP); }

    @Override
    public int getLowStockCount() {
        return (int) repo.getAll().stream().filter(p -> p.getSoLuong() <= 5).count();
    }

    @Override
    public void processCheckout(Map<String, Integer> cartItems) throws Exception {

        for (Map.Entry<String, Integer> entry : cartItems.entrySet()) {
            Product p = repo.findByMaSP(entry.getKey());
            if (p == null) throw new Exception("Sản phẩm " + entry.getKey() + " không tồn tại!");
            if (p.getSoLuong() < entry.getValue())
                throw new Exception("[" + p.getTenSP() + "] không đủ tồn kho. Còn: " + p.getSoLuong());
        }

        for (Map.Entry<String, Integer> entry : cartItems.entrySet()) {
            Product p = repo.findByMaSP(entry.getKey());
            p.setSoLuong(p.getSoLuong() - entry.getValue());
            repo.update(p);
        }
    }
}