package com.library.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ExtensionView extends JFrame {
    public JTable table;
    public DefaultTableModel model;
    
    public JButton btnApprove = new JButton("Approve (+7 Days)");
    public JButton btnReject = new JButton("Reject Request");
    public JButton btnRefresh = new JButton("Refresh");

    public ExtensionView() {
        setTitle("Extension Requests");
        setSize(900, 500);
        setLocationRelativeTo(null);
        getContentPane().setBackground(StyleHelper.DARK_BG_MAIN);
        setLayout(new BorderLayout());

        JLabel lblInfo = new JLabel("Pending Requests", SwingConstants.CENTER);
        lblInfo.setFont(StyleHelper.HEADER_FONT);
        lblInfo.setForeground(StyleHelper.TEXT_WHITE);
        lblInfo.setBorder(new EmptyBorder(15, 0, 15, 0));
        add(lblInfo, BorderLayout.NORTH);

        String[] cols = {"ID", "Student", "Book", "Due Date", "Reason", "Status"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        StyleHelper.styleTable(table);
        table.removeColumn(table.getColumnModel().getColumn(0));
        
        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(StyleHelper.DARK_BG_MAIN);
        scroll.setBackground(StyleHelper.DARK_BG_MAIN);
        scroll.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 30));
        add(scroll, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.setBackground(StyleHelper.DARK_BG_MAIN);
        bottom.setBorder(new EmptyBorder(15, 0, 15, 0));
        
        StyleHelper.styleButton(btnRefresh, StyleHelper.BTN_PRIMARY);
        StyleHelper.styleButton(btnApprove, StyleHelper.BTN_SUCCESS);
        StyleHelper.styleButton(btnReject, StyleHelper.BTN_DANGER);
        
        bottom.add(btnRefresh);
        bottom.add(btnApprove);
        bottom.add(btnReject);
        add(bottom, BorderLayout.SOUTH);
    }
}