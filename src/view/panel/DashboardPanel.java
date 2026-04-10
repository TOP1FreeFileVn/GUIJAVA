package view.panel;

import view.utils.UIConfig;
import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {
    private JLabel lblRevenueValue;
    private JLabel lblLowStockValue;

    public DashboardPanel() {
        setLayout(new GridLayout(1, 2, 20, 20));
        setBackground(UIConfig.C_BG);
        setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JPanel revenueCard = createCard("Tổng Doanh Thu Hôm Nay", UIConfig.C_SUCCESS);
        lblRevenueValue = new JLabel("0 VNĐ", SwingConstants.CENTER);
        lblRevenueValue.setForeground(UIConfig.C_WHITE);
        lblRevenueValue.setFont(UIConfig.F_BIG);
        revenueCard.add(lblRevenueValue, BorderLayout.CENTER);

        JPanel lowStockCard = createCard("Sản Phẩm Sắp Hết (<= 5)", UIConfig.C_DANGER);
        lblLowStockValue = new JLabel("0 Sản phẩm", SwingConstants.CENTER);
        lblLowStockValue.setForeground(UIConfig.C_WHITE);
        lblLowStockValue.setFont(UIConfig.F_BIG);
        lowStockCard.add(lblLowStockValue, BorderLayout.CENTER);

        add(revenueCard);
        add(lowStockCard);
    }

    public void updateStats(long revenue, int lowStockCount) {
        lblRevenueValue.setText(String.format("%,d VNĐ", revenue));
        lblLowStockValue.setText(lowStockCount + " Sản phẩm");
    }

    private JPanel createCard(String title, Color color) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(color);
        card.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));
        JLabel lbl = new JLabel(title, SwingConstants.CENTER);
        lbl.setForeground(UIConfig.C_WHITE);
        lbl.setFont(UIConfig.F_TITLE);
        card.add(lbl, BorderLayout.NORTH);
        return card;
    }
}