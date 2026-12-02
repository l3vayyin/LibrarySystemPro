package com.library.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HistoryView extends JFrame {
    public JTable table;
    public DefaultTableModel model;
    public JButton btnRefresh = new JButton("Refresh Log");

    public HistoryView() {
        setTitle("My Loan History");
        setSize(900, 600);
        setLocationRelativeTo(null);
        getContentPane().setBackground(StyleHelper.DARK_BG_MAIN);
        setLayout(new BorderLayout());

        JLabel lblTitle = new JLabel("Transaction Log", SwingConstants.CENTER);
        lblTitle.setFont(StyleHelper.HEADER_FONT);
        lblTitle.setForeground(StyleHelper.TEXT_WHITE);
        lblTitle.setBorder(new EmptyBorder(20, 0, 20, 0));
        add(lblTitle, BorderLayout.NORTH);

        String[] cols = {"Book Title", "Issue Date", "Due Date", "Return Date", "Status"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        StyleHelper.styleTable(table);
        
        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(StyleHelper.DARK_BG_MAIN);
        scroll.setBackground(StyleHelper.DARK_BG_MAIN);
        
        // --- THE FIX: ADD 30px GAP ON SIDES ---
        scroll.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 30)); 
        // --------------------------------------
        
        add(scroll, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setBackground(StyleHelper.DARK_BG_MAIN);
        bottom.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        StyleHelper.stylePrimaryButton(btnRefresh);
        bottom.add(btnRefresh);
        
        add(bottom, BorderLayout.SOUTH);
    }
}