package controller;

import model.entity.Product;
import model.service.IProductService;
import view.panel.ProductPanel;
import view.panel.PosPanel;
import view.panel.DashboardPanel;

import java.util.Map;

public class ProductController {
    private final IProductService productService;

    // View references (để controller cập nhật UI sau khi xử lý)
    private ProductPanel productPanel;
    private PosPanel posPanel;
    private DashboardPanel dashboardPanel;

    private long totalDailyRevenue = 0;

    public ProductController(IProductService productService) {
        this.productService = productService;
    }

    public void setProductPanel(ProductPanel p) { this.productPanel = p; }
    public void setPosPanel(PosPanel p) { this.posPanel = p; }
    public void setDashboardPanel(DashboardPanel p) { this.dashboardPanel = p; }

    public void refreshAll() {
        if (productPanel != null) productPanel.loadTableData();
        if (productPanel != null) productPanel.clearFields();
        if (posPanel != null) posPanel.refreshCombo();
        if (dashboardPanel != null)
            dashboardPanel.updateStats(totalDailyRevenue, productService.getLowStockCount());
    }

    public void handleAddProduct(String maSP, String tenSP, String soLuongStr, String giaStr)
            throws IllegalArgumentException {
        int soLuong = parseIntOrThrow(soLuongStr, "Số lượng phải là số nguyên!");
        long gia = parseLongOrThrow(giaStr, "Giá bán phải là số hợp lệ!");
        productService.addProduct(new Product(maSP.trim(), tenSP.trim(), soLuong, gia));
        refreshAll();
    }

    public void handleUpdateProduct(String maSP, String tenSP, String soLuongStr, String giaStr)
            throws IllegalArgumentException {
        int soLuong = parseIntOrThrow(soLuongStr, "Số lượng phải là số nguyên!");
        long gia = parseLongOrThrow(giaStr, "Giá bán phải là số hợp lệ!");
        productService.updateProduct(new Product(maSP.trim(), tenSP.trim(), soLuong, gia));
        refreshAll();
    }

    public void handleDeleteProduct(String maSP) {
        productService.deleteProduct(maSP);
        refreshAll();
    }

    public java.util.List<Product> getAllProducts() {
        return productService.getAllProducts();
    }


    public void handleCheckout(Map<String, Integer> cartItems, long totalCash) throws Exception {
        productService.processCheckout(cartItems);
        totalDailyRevenue += totalCash;
        refreshAll();
    }

    public long getTotalDailyRevenue() { return totalDailyRevenue; }

    private int parseIntOrThrow(String val, String msg) {
        try { return Integer.parseInt(val.trim()); }
        catch (NumberFormatException e) { throw new IllegalArgumentException(msg); }
    }

    private long parseLongOrThrow(String val, String msg) {
        try { return Long.parseLong(val.trim()); }
        catch (NumberFormatException e) { throw new IllegalArgumentException(msg); }
    }
}