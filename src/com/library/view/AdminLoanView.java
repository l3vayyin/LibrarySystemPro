package com.library.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AdminLoanView extends JFrame {
    public JTable table;
    public DefaultTableModel model;
    
    // FILTERS
    public JTextField txtSearch = new JTextField(15);
    public JComboBox<String> cmbMonth = new JComboBox<>(new String[]{"All Months", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"});
    public JComboBox<String> cmbYear = new JComboBox<>(new String[]{"All Years", "2025", "2026", "2027", "2028"}); 
    
    // BUTTONS
    public JToggleButton btnHistory = new JToggleButton("Show History"); 
    public JButton btnFilter = new JButton("Filter");
    public JButton btnReset = new JButton("Reset");
    public JButton btnReturn = new JButton("Manual Return");

    public AdminLoanView() {
        setTitle("Loan Registry");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        getContentPane().setBackground(StyleHelper.DARK_BG_MAIN);
        setLayout(new BorderLayout());

        // --- TOP PANEL (FILTERS) ---
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        topPanel.setBackground(StyleHelper.DARK_BG_MAIN);
        topPanel.setBorder(new EmptyBorder(10, 20, 0, 20));
        
        JLabel l1 = new JLabel("Search:"); l1.setForeground(StyleHelper.TEXT_GREY);
        StyleHelper.styleDarkField(txtSearch);
        
        JLabel l2 = new JLabel("Month:"); l2.setForeground(StyleHelper.TEXT_GREY);
        StyleHelper.styleComboBox(cmbMonth);
        
        JLabel l3 = new JLabel("Year:"); l3.setForeground(StyleHelper.TEXT_GREY);
        StyleHelper.styleComboBox(cmbYear);
        
        // --- BUTTONS WITH NEW COLORS ---
        StyleHelper.styleButton(btnFilter, StyleHelper.BTN_PRIMARY); // Ocean Blue
        StyleHelper.styleButton(btnReset, StyleHelper.BTN_NEUTRAL);  // Slate Grey
        
        // Style Toggle
        styleToggleButton(btnHistory);

        topPanel.add(l1); topPanel.add(txtSearch);
        topPanel.add(l2); topPanel.add(cmbMonth);
        topPanel.add(l3); topPanel.add(cmbYear);
        topPanel.add(btnFilter); 
        topPanel.add(btnReset);
        topPanel.add(Box.createHorizontalStrut(20)); 
        topPanel.add(btnHistory); 
        
        add(topPanel, BorderLayout.NORTH);

        // --- TABLE ---
        String[] cols = {"ID", "Student", "Book", "Issue", "Due", "Return", "Status"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        StyleHelper.styleTable(table);
        table.removeColumn(table.getColumnModel().getColumn(0)); 
        
        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(StyleHelper.DARK_BG_MAIN);
        scroll.setBackground(StyleHelper.DARK_BG_MAIN);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 30, 0, 30)); 
        add(scroll, BorderLayout.CENTER);
        
        // --- BOTTOM PANEL ---
        JPanel bottom = new JPanel();
        bottom.setBackground(StyleHelper.DARK_BG_MAIN);
        bottom.setBorder(new EmptyBorder(10, 0, 20, 0));
        
        StyleHelper.styleButton(btnReturn, StyleHelper.BTN_DANGER); // Red
        bottom.add(btnReturn);
        add(bottom, BorderLayout.SOUTH);
    }

    private void styleToggleButton(JToggleButton btn) {
        btn.setBackground(StyleHelper.DARK_BG_SECONDARY);
        btn.setForeground(StyleHelper.TEXT_GREY);
        btn.setFont(StyleHelper.BUTTON_FONT);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(new Color(80,80,80)));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(140, 38));
        
        btn.addActionListener(e -> {
            if (btn.isSelected()) {
                btn.setBackground(new Color(22, 160, 133)); // Teal for Active State
                btn.setForeground(Color.WHITE);
                btn.setText("Hide History");
            } else {
                btn.setBackground(StyleHelper.DARK_BG_SECONDARY);
                btn.setForeground(StyleHelper.TEXT_GREY);
                btn.setText("Show History");
            }
        });
    }
}