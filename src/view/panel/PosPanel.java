package view.panel;

import controller.ProductController;
import model.entity.Product;
import view.components.ModernButton;
import view.components.TableFactory;
import view.utils.UIConfig;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class PosPanel extends JPanel {
    private final ProductController controller;
    private DefaultTableModel cartModel;
    private JTable cartTable;
    private JComboBox<Product> cbProducts;
    private JSpinner spnQty;
    private JLabel lblTotal;


    private final Map<String, Long> priceMap = new HashMap<>();
    private final Map<String, Integer> qtyMap = new HashMap<>();
    private long totalCash = 0;

    public PosPanel(ProductController controller) {
        this.controller = controller;
        setLayout(new BorderLayout(10, 10));
        setBackground(UIConfig.C_BG);
        setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        add(buildTopPanel(), BorderLayout.NORTH);
        add(buildCartTable(), BorderLayout.CENTER);
        add(buildBottomPanel(), BorderLayout.SOUTH);
    }

    private JPanel buildTopPanel() {
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 10));
        top.setBackground(UIConfig.C_WHITE);
        top.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240)), "Chọn sản phẩm",
                TitledBorder.LEFT, TitledBorder.TOP, UIConfig.F_BOLD, UIConfig.C_SUBTEXT));

        cbProducts = new JComboBox<>();
        cbProducts.setPreferredSize(new Dimension(300, 32));
        spnQty = new JSpinner(new SpinnerNumberModel(1, 1, 999, 1));
        spnQty.setPreferredSize(new Dimension(70, 32));

        ModernButton btnAdd    = new ModernButton("Thêm vào giỏ", UIConfig.C_SUCCESS);
        ModernButton btnRemove = new ModernButton("Xóa dòng",     UIConfig.C_DANGER);

        top.add(UIConfig.makeLabel("Sản phẩm:")); top.add(cbProducts);
        top.add(UIConfig.makeLabel("Số lượng:")); top.add(spnQty);
        top.add(btnAdd); top.add(btnRemove);

        btnAdd.addActionListener(e -> onAddToCart());
        btnRemove.addActionListener(e -> onRemoveFromCart());
        return top;
    }

    private JScrollPane buildCartTable() {
        String[] cols = {"Mã SP", "Tên sản phẩm", "Đơn giá", "Số lượng", "Thành tiền"};
        cartModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        cartTable = TableFactory.create(cartModel);
        return new JScrollPane(cartTable);
    }

    private JPanel buildBottomPanel() {
        lblTotal = new JLabel("TỔNG CỘNG:  0 VNĐ");
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTotal.setForeground(UIConfig.C_DANGER);

        ModernButton btnCheckout = new ModernButton("XÁC NHẬN THANH TOÁN", UIConfig.C_PRIMARY);
        btnCheckout.setPreferredSize(new Dimension(240, 42));
        btnCheckout.addActionListener(e -> onCheckout());

        JPanel bottom = new JPanel(new BorderLayout(10, 0));
        bottom.setBackground(UIConfig.C_BG);
        bottom.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        bottom.add(lblTotal, BorderLayout.WEST);
        bottom.add(btnCheckout, BorderLayout.EAST);
        return bottom;
    }

    private void onAddToCart() {
        Product selected = (Product) cbProducts.getSelectedItem();
        if (selected == null) return;
        int qty = (int) spnQty.getValue();
        String maSP = selected.getMaSP();
        int currentInCart = qtyMap.getOrDefault(maSP, 0);

        if (currentInCart + qty > selected.getSoLuong()) {
            JOptionPane.showMessageDialog(this,
                    "Kho không đủ! Còn: " + selected.getSoLuong() + ", Đang trong giỏ: " + currentInCart,
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int existingRow = findRowByMaSP(maSP);
        int newQty = currentInCart + qty;
        long sub = newQty * selected.getGiaBan();

        if (existingRow != -1) {
            cartModel.setValueAt(newQty, existingRow, 3);
            cartModel.setValueAt(String.format("%,d", sub), existingRow, 4);
        } else {
            cartModel.addRow(new Object[]{
                    maSP, selected.getTenSP(),
                    String.format("%,d", selected.getGiaBan()),
                    newQty, String.format("%,d", sub)
            });
            priceMap.put(maSP, selected.getGiaBan()); // Lưu giá gốc
        }
        qtyMap.put(maSP, newQty);
        updateTotal();
        spnQty.setValue(1);
    }

    private void onRemoveFromCart() {
        int row = cartTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Chọn dòng cần xóa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String maSP = cartModel.getValueAt(row, 0).toString();
        qtyMap.remove(maSP);
        priceMap.remove(maSP);
        cartModel.removeRow(row);
        updateTotal();
    }

    private void onCheckout() {
        if (cartModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Giỏ hàng trống!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            controller.handleCheckout(new HashMap<>(qtyMap), totalCash);
            JOptionPane.showMessageDialog(this,
                    "Thanh toán thành công!\nThu được: " + String.format("%,d VNĐ", totalCash));
            cartModel.setRowCount(0);
            qtyMap.clear();
            priceMap.clear();
            updateTotal();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void refreshCombo() {
        if (cbProducts == null) return;
        cbProducts.removeAllItems();
        controller.getAllProducts().forEach(cbProducts::addItem);
    }

    private void updateTotal() {
        totalCash = 0;
        for (Map.Entry<String, Integer> e : qtyMap.entrySet()) {
            totalCash += priceMap.getOrDefault(e.getKey(), 0L) * e.getValue();
        }
        lblTotal.setText("TỔNG CỘNG:  " + String.format("%,d VNĐ", totalCash));
    }

    private int findRowByMaSP(String maSP) {
        for (int i = 0; i < cartModel.getRowCount(); i++) {
            if (cartModel.getValueAt(i, 0).equals(maSP)) return i;
        }
        return -1;
    }
}