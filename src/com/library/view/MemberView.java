package com.library.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MemberView extends JFrame {
    public JTable table;
    public DefaultTableModel model;
    
    public JButton btnRefresh = new JButton("Refresh List");
    public JButton btnEdit = new JButton("Edit Member");
    public JButton btnDelete = new JButton("Delete Member");

    public MemberView() {
        setTitle("Manage Members");
        setSize(900, 600);
        setLocationRelativeTo(null);
        getContentPane().setBackground(StyleHelper.DARK_BG_MAIN);
        setLayout(new BorderLayout());

        JLabel lblTitle = new JLabel("Registered Members", SwingConstants.CENTER);
        lblTitle.setFont(StyleHelper.HEADER_FONT);
        lblTitle.setForeground(StyleHelper.TEXT_WHITE);
        lblTitle.setBorder(new EmptyBorder(20, 0, 10, 0));
        add(lblTitle, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"ID", "Name", "Phone", "Email", "Trust Score"}, 0);
        table = new JTable(model);
        StyleHelper.styleTable(table);
        table.removeColumn(table.getColumnModel().getColumn(0));
        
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
        StyleHelper.stylePrimaryButton(btnEdit);
        StyleHelper.stylePrimaryButton(btnDelete);
        btnDelete.setBackground(new Color(231, 76, 60));

        bottom.add(btnRefresh);
        bottom.add(btnEdit);
        bottom.add(btnDelete);
        add(bottom, BorderLayout.SOUTH);
    }
}