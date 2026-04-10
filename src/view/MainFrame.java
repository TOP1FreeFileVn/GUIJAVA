package view;

import controller.ProductController;
import model.service.ProductService;
import view.panel.DashboardPanel;
import view.panel.PosPanel;
import view.panel.ProductPanel;
import view.utils.UIConfig;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    public MainFrame() {
        // Khởi tạo Service & Controller
        ProductController controller = new ProductController(new ProductService());

        // Tạo các panel, truyền controller
        DashboardPanel dashboardPanel = new DashboardPanel();
        ProductPanel   productPanel   = new ProductPanel(controller);
        PosPanel       posPanel       = new PosPanel(controller);

        // Gắn view vào controller
        controller.setDashboardPanel(dashboardPanel);
        controller.setProductPanel(productPanel);
        controller.setPosPanel(posPanel);

        setTitle("Phần Mềm Quản Lý Cửa Hàng");
        setSize(960, 640);
        setMinimumSize(new Dimension(820, 540));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(UIConfig.F_BOLD);
        tabs.addTab("  Tổng quan         ", dashboardPanel);
        tabs.addTab("  Quản lý Sản phẩm  ", productPanel);
        tabs.addTab("  Bán hàng          ", posPanel);
        add(tabs);

        // Load dữ liệu lần đầu
        controller.refreshAll();
    }
}