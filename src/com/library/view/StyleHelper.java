package com.library.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicArrowButton;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicTabbedPaneUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class StyleHelper {
    // --- COLORS ---
    public static final Color DARK_BG_MAIN = new Color(30, 30, 30);
    public static final Color DARK_BG_SECONDARY = new Color(45, 45, 45);
    
    // ACTION COLORS
    public static final Color BTN_PRIMARY = new Color(52, 152, 219);
    public static final Color BTN_DANGER = new Color(231, 76, 60);
    public static final Color BTN_SUCCESS = new Color(46, 204, 113);
    public static final Color BTN_NEUTRAL = new Color(149, 165, 166);
    public static final Color ACCENT_PURPLE = new Color(155, 89, 182);
    public static final Color ACCENT_GREEN = new Color(212, 255, 51);

    // DARKER RANKING COLORS
    public static final Color RANK_GOLD = new Color(70, 60, 20);
    public static final Color RANK_SILVER = new Color(60, 65, 70);
    public static final Color RANK_BRONZE = new Color(75, 50, 30);

    public static final Color TEXT_WHITE = new Color(255, 255, 255);
    public static final Color TEXT_BLACK = new Color(0, 0, 0); 
    public static final Color TEXT_GREY = new Color(200, 200, 200);

    // FONTS
    public static final Font HEADER_FONT = new Font("SansSerif", Font.BOLD, 24);
    public static final Font CARD_HEADER = new Font("SansSerif", Font.BOLD, 20);
    public static final Font BUTTON_FONT = new Font("SansSerif", Font.BOLD, 14);
    public static final Font NORMAL_FONT = new Font("SansSerif", Font.PLAIN, 14);
    public static final Font CARD_TITLE_FONT = new Font("SansSerif", Font.BOLD, 16); 
    public static final Font HEADLINE_FONT = new Font("SansSerif", Font.BOLD, 32);
    public static final Font SUBHEAD_FONT = new Font("SansSerif", Font.PLAIN, 18);
    public static final Font SUBTITLE_FONT = new Font("SansSerif", Font.PLAIN, 14);

    // --- BUTTONS ---
    public static void styleButton(JButton btn, Color bg) {
        btn.setFont(BUTTON_FONT);
        btn.setBackground(bg); 
        btn.setForeground(TEXT_BLACK);
        btn.setFocusPainted(false); // Removes line on buttons
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }

    public static void stylePrimaryButton(JButton btn) { 
        styleButton(btn, BTN_PRIMARY); 
    }
    
    public static void styleLinkButton(JButton btn) {
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setForeground(TEXT_GREY);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setForeground(TEXT_WHITE); }
            public void mouseExited(MouseEvent e) { btn.setForeground(TEXT_GREY); }
        });
    }

    // --- INPUT FIELDS ---
    public static void styleDarkField(JTextField txt) {
        txt.setBackground(DARK_BG_SECONDARY);
        txt.setForeground(TEXT_WHITE);
        txt.setCaretColor(TEXT_WHITE);
        txt.setFont(NORMAL_FONT);
        txt.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(80, 80, 80), 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
    }

    // --- COMBO BOXES ---
    public static void styleComboBox(JComboBox<String> box) {
        box.setFont(NORMAL_FONT);
        box.setBackground(Color.WHITE); 
        box.setForeground(Color.BLACK); 
    }

    // --- TABLES ---
    public static void styleTable(JTable table) {
        table.setBackground(DARK_BG_SECONDARY);
        table.setForeground(TEXT_WHITE);
        table.setSelectionBackground(BTN_PRIMARY);
        table.setSelectionForeground(TEXT_WHITE);
        table.setGridColor(new Color(80, 80, 80));
        table.setRowHeight(30);
        table.setFont(NORMAL_FONT);
        table.setShowVerticalLines(false);
        table.setFillsViewportHeight(true);
        
        JTableHeader header = table.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                l.setBackground(new Color(60, 60, 60)); 
                l.setForeground(TEXT_WHITE);
                l.setFont(BUTTON_FONT);
                l.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(80,80,80)));
                return l;
            }
        });
        header.setBackground(new Color(60, 60, 60));
    }

    // --- ROUNDED PANELS ---
    public static class RoundedPanel extends JPanel {
        private Color backgroundColor;
        public RoundedPanel(Color bgColor) { this.backgroundColor = bgColor; setOpaque(false); }
        public void setBackground(Color bg) { this.backgroundColor = bg; super.setBackground(bg); repaint(); }
        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g); Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(backgroundColor); g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
        }
    }

    public static void makeCardClickable(JPanel panel, JButton targetBtn, Color normalColor) {
        panel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        MouseAdapter clicker = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) { targetBtn.doClick(); }
            @Override
            public void mouseEntered(MouseEvent e) {
                if(panel instanceof RoundedPanel) ((RoundedPanel)panel).setBackground(normalColor.brighter());
                else panel.setBackground(normalColor.brighter());
            }
            @Override
            public void mouseExited(MouseEvent e) {
                if(panel instanceof RoundedPanel) ((RoundedPanel)panel).setBackground(normalColor);
                else panel.setBackground(normalColor);
            }
        };
        panel.addMouseListener(clicker);
        for(Component c : panel.getComponents()) {
            c.addMouseListener(clicker);
            c.setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
    }
    
    // --- TABS (The fix for the line) ---
    public static void styleCustomTabs(JTabbedPane tabPane) {
        tabPane.setFont(new Font("SansSerif", Font.BOLD, 14));
        tabPane.setBackground(DARK_BG_SECONDARY);
        tabPane.setForeground(Color.BLACK);
        
        // THIS REMOVES THE FOCUS LINE
        tabPane.setFocusable(false);
        tabPane.setRequestFocusEnabled(false);
    }
    
    // Dummies
    public static void styleActionCard(JButton btn, Color bg) {}
    public static void styleSidebarButton(JButton btn) {}
    
    // Legacy constants to prevent crashes
    public static final Color MB_YELLOW = new Color(255, 206, 0);
    public static final Color MB_BLACK = new Color(20, 20, 20);
    public static final Color BG_GREY = new Color(245, 245, 245);
    public static final Color BG_CARD = DARK_BG_SECONDARY;
    public static final Color FIELD_BG = DARK_BG_SECONDARY;
    public static final Color FIELD_BORDER = new Color(80, 80, 80);
}