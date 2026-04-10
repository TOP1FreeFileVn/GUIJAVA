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
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ProductPanel extends JPanel {
    private final ProductController controller;
    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField txtMaSP, txtTenSP, txtSoLuong, txtGia;

    public ProductPanel(ProductController controller) {
        this.controller = controller;
        setLayout(new BorderLayout(10, 10));
        setBackground(UIConfig.C_BG);
        setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        add(buildFormPanel(), BorderLayout.NORTH);
        add(buildTablePanel(), BorderLayout.CENTER);
        attachListeners();
    }


    private JPanel buildFormPanel() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(UIConfig.C_WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(226, 232, 240)), "Thông tin sản phẩm",
                TitledBorder.LEFT, TitledBorder.TOP, UIConfig.F_BOLD, UIConfig.C_SUBTEXT));

        txtMaSP = UIConfig.makeField(); txtTenSP = UIConfig.makeField();
        txtSoLuong = UIConfig.makeField(); txtGia = UIConfig.makeField();

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6, 8, 6, 8);
        gc.fill = GridBagConstraints.HORIZONTAL;
        addRow(formPanel, gc, 0, "Mã SP:", txtMaSP, "Tên SP:", txtTenSP);
        addRow(formPanel, gc, 1, "Số lượng:", txtSoLuong, "Giá bán (VNĐ):", txtGia);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        btnPanel.setBackground(UIConfig.C_WHITE);
        ModernButton btnAdd    = new ModernButton("Thêm mới",  UIConfig.C_SUCCESS);
        ModernButton btnEdit   = new ModernButton("Cập nhật",  UIConfig.C_PRIMARY);
        ModernButton btnDelete = new ModernButton("Xóa",       UIConfig.C_DANGER);
        ModernButton btnClear  = new ModernButton("Làm mới",   UIConfig.C_WARNING);
        btnPanel.add(btnAdd); btnPanel.add(btnEdit);
        btnPanel.add(btnDelete); btnPanel.add(btnClear);


        btnAdd.addActionListener(e -> onAdd());
        btnEdit.addActionListener(e -> onEdit());
        btnDelete.addActionListener(e -> onDelete());
        btnClear.addActionListener(e -> clearFields());

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(UIConfig.C_WHITE);
        wrapper.add(formPanel, BorderLayout.CENTER);
        wrapper.add(btnPanel, BorderLayout.SOUTH);
        return wrapper;
    }

    private JScrollPane buildTablePanel() {
        String[] cols = {"Mã SP", "Tên SP", "Số Lượng Tồn", "Giá Bán (VNĐ)"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = TableFactory.create(tableModel);
        return new JScrollPane(table);
    }

    private void attachListeners() {
        table.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    txtMaSP.setText(tableModel.getValueAt(row, 0).toString());
                    txtTenSP.setText(tableModel.getValueAt(row, 1).toString());
                    txtSoLuong.setText(tableModel.getValueAt(row, 2).toString());
                    txtGia.setText(tableModel.getValueAt(row, 3).toString().replace(",", ""));
                    txtMaSP.setEnabled(false);
                }
            }
        });
    }

    private void onAdd() {
        if (!validateEmpty()) return;
        try {
            controller.handleAddProduct(
                    txtMaSP.getText(), txtTenSP.getText(),
                    txtSoLuong.getText(), txtGia.getText());
            JOptionPane.showMessageDialog(this, "Thêm sản phẩm thành công!");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onEdit() {
        if (table.getSelectedRow() < 0) {
            JOptionPane.showMessageDialog(this, "Chọn sản phẩm cần sửa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!validateEmpty()) return;
        try {
            controller.handleUpdateProduct(
                    txtMaSP.getText(), txtTenSP.getText(),
                    txtSoLuong.getText(), txtGia.getText());
            JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onDelete() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Chọn sản phẩm để xóa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String ma = tableModel.getValueAt(row, 0).toString();
        if (JOptionPane.showConfirmDialog(this,
                "Xóa sản phẩm " + ma + "?", "Xác nhận",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            controller.handleDeleteProduct(ma);
        }
    }

    public void loadTableData() {
        tableModel.setRowCount(0);
        for (Product p : controller.getAllProducts()) {
            tableModel.addRow(new Object[]{
                    p.getMaSP(), p.getTenSP(),
                    p.getSoLuong(), String.format("%,d", p.getGiaBan())
            });
        }
    }

    public void clearFields() {
        txtMaSP.setText(""); txtTenSP.setText("");
        txtSoLuong.setText(""); txtGia.setText("");
        txtMaSP.setEnabled(true);
        table.clearSelection();
    }


    private boolean validateEmpty() {
        if (txtMaSP.getText().trim().isEmpty() || txtTenSP.getText().trim().isEmpty()
                || txtSoLuong.getText().trim().isEmpty() || txtGia.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng điền đầy đủ thông tin!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private void addRow(JPanel p, GridBagConstraints gc, int row,
                        String l1, JTextField f1, String l2, JTextField f2) {
        gc.gridy = row;
        gc.gridx = 0; gc.weightx = 0; p.add(UIConfig.makeLabel(l1), gc);
        gc.gridx = 1; gc.weightx = 1; p.add(f1, gc);
        gc.gridx = 2; gc.weightx = 0; p.add(UIConfig.makeLabel(l2), gc);
        gc.gridx = 3; gc.weightx = 1; p.add(f2, gc);
    }
}