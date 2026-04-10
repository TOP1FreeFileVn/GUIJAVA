package view.utils;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class UIConfig {
    public static final Color C_BG      = new Color(245, 247, 250);
    public static final Color C_PRIMARY = new Color(67, 97, 238);
    public static final Color C_SUCCESS = new Color(34, 197, 94);
    public static final Color C_DANGER  = new Color(239, 68, 68);
    public static final Color C_WARNING = new Color(251, 146, 60);
    public static final Color C_WHITE   = Color.WHITE;
    public static final Color C_TEXT    = new Color(30, 41, 59);
    public static final Color C_SUBTEXT = new Color(100, 116, 139);

    public static final Font F_TITLE = new Font("Segoe UI", Font.BOLD, 15);
    public static final Font F_BODY  = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font F_BOLD  = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font F_BIG   = new Font("Segoe UI", Font.BOLD, 22);


    public static JLabel makeLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(F_BOLD);
        return lbl;
    }

    public static JTextField makeField() {
        JTextField f = new JTextField();
        f.setFont(F_BODY);
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225), 1, true),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        return f;
    }
}