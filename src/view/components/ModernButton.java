package view.components;

import view.utils.UIConfig;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class ModernButton extends JButton {
    private final Color bgColor;

    public ModernButton(String text, Color bgColor) {
        super(text);
        this.bgColor = bgColor;
        setFont(UIConfig.F_BOLD);
        setForeground(UIConfig.C_WHITE);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setPreferredSize(new Dimension(getPreferredSize().width + 16, 34));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        if (getModel().isPressed())       g2.setColor(bgColor.darker().darker());
        else if (getModel().isRollover()) g2.setColor(bgColor.darker());
        else                              g2.setColor(bgColor);
        g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 10, 10));
        g2.dispose();
        super.paintComponent(g);
    }
}