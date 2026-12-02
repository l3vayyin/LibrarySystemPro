package com.library.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LoanView extends JFrame {
    public JTable table;
    public DefaultTableModel model;
    public JButton btnReturn = new JButton("Return Book");
    public JButton btnRequestExt = new JButton("Request Extension");

    public LoanView() {
        setTitle("My Books");
        setSize(900, 500);
        setLocationRelativeTo(null);
        getContentPane().setBackground(StyleHelper.DARK_BG_MAIN);
        setLayout(new BorderLayout());

        String[] cols = {"ID", "Book Title", "Issue Date", "Due Date", "Ext. Status", "Status"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        StyleHelper.styleTable(table);
        table.removeColumn(table.getColumnModel().getColumn(0));
        
        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(StyleHelper.DARK_BG_MAIN);
        scroll.setBackground(StyleHelper.DARK_BG_MAIN);
        scroll.setBorder(BorderFactory.createEmptyBorder(20, 30, 0, 30));
        add(scroll, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setBackground(StyleHelper.DARK_BG_MAIN);
        bottom.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        StyleHelper.styleButton(btnRequestExt, StyleHelper.BTN_PRIMARY);
        StyleHelper.styleButton(btnReturn, StyleHelper.BTN_SUCCESS);
        
        bottom.add(btnRequestExt);
        bottom.add(btnReturn);
        add(bottom, BorderLayout.SOUTH);
    }
}