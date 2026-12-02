package com.library.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ProfileView extends JFrame {
    // INFO LABELS
    public JLabel lblNameVal = new JLabel("-");
    public JLabel lblPhoneVal = new JLabel("-");
    public JLabel lblEmailVal = new JLabel("-");
    public JLabel lblRankVal = new JLabel("# -"); 
    
    // NEW STATS LABELS
    public JLabel lblTrustVal = new JLabel("0");
    public JLabel lblLimitVal = new JLabel("0");

    // EDIT FIELDS
    public JTextField txtName = new JTextField(20);
    public JTextField txtPhone = new JTextField(20);
    public JTextField txtEmail = new JTextField(20);
    public JPasswordField txtPass = new JPasswordField(20);
    
    // PANELS
    public JPanel pnlDisplay = new JPanel(new BorderLayout());
    public JPanel pnlEdit = new JPanel(new GridBagLayout());
    
    // BUTTONS
    public JButton btnEdit = new JButton("Edit Information");
    public JButton btnSave = new JButton("Save Changes");
    public JButton btnCancel = new JButton("Cancel");
    public JButton btnBack = new JButton("Back");

    public ProfileView() {
        setTitle("My Profile");
        setSize(550, 750);
        setLocationRelativeTo(null);
        getContentPane().setBackground(StyleHelper.DARK_BG_MAIN);
        setLayout(new BorderLayout());

        // --- TOP HEADER ---
        JPanel header = new JPanel(new GridLayout(2, 1));
        header.setBackground(StyleHelper.DARK_BG_MAIN);
        header.setBorder(new EmptyBorder(30, 0, 20, 0));
        
        JLabel title = new JLabel("Student Profile", SwingConstants.CENTER);
        title.setFont(StyleHelper.HEADLINE_FONT);
        title.setForeground(Color.WHITE);
        
        lblRankVal.setHorizontalAlignment(SwingConstants.CENTER);
        lblRankVal.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblRankVal.setForeground(new Color(255, 215, 0)); // Gold
        
        header.add(title);
        header.add(lblRankVal);
        add(header, BorderLayout.NORTH);

        // --- MAIN CONTAINER ---
        JPanel container = new JPanel(new CardLayout());
        container.setOpaque(false);
        
        setupDisplayPanel();
        setupEditPanel();
        
        container.add(pnlDisplay, "DISPLAY");
        container.add(pnlEdit, "EDIT");
        add(container, BorderLayout.CENTER);
    }

    private void setupDisplayPanel() {
        // 1. Info Card
        StyleHelper.RoundedPanel card = new StyleHelper.RoundedPanel(StyleHelper.DARK_BG_SECONDARY);
        card.setLayout(new GridBagLayout());
        card.setBorder(new EmptyBorder(20, 30, 20, 30));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.CENTER;

        addStat(card, "Full Name", lblNameVal, gbc, 0);
        addStat(card, "Phone Number", lblPhoneVal, gbc, 2);
        addStat(card, "Email Address", lblEmailVal, gbc, 4);

        // 2. Stats Row (Trust & Limit)
        JPanel statsRow = new JPanel(new GridLayout(1, 2, 20, 0));
        statsRow.setOpaque(false);
        statsRow.setBorder(new EmptyBorder(20, 0, 0, 0));
        
        statsRow.add(createMiniCard("Trust Score", lblTrustVal, new Color(46, 204, 113))); // Green
        statsRow.add(createMiniCard("Borrow Limit", lblLimitVal, new Color(52, 152, 219))); // Blue
        
        gbc.gridy = 6;
        card.add(statsRow, gbc);

        // 3. Wrapper to center everything
        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapper.setBackground(StyleHelper.DARK_BG_MAIN);
        wrapper.add(card);
        
        // 4. Buttons at bottom
        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.setBackground(StyleHelper.DARK_BG_MAIN);
        StyleHelper.styleButton(btnEdit, StyleHelper.BTN_PRIMARY);
        StyleHelper.styleLinkButton(btnBack);
        btnPanel.add(btnEdit);
        btnPanel.add(btnBack);

        pnlDisplay.add(wrapper, BorderLayout.CENTER);
        pnlDisplay.add(btnPanel, BorderLayout.SOUTH);
    }

    private void setupEditPanel() {
        pnlEdit.setBackground(StyleHelper.DARK_BG_MAIN);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 0, 5, 0);
        gbc.gridx = 0; gbc.gridy = 0;

        addInput(pnlEdit, "Full Name", txtName, gbc, 0);
        addInput(pnlEdit, "Phone Number", txtPhone, gbc, 2);
        addInput(pnlEdit, "Email Address", txtEmail, gbc, 4);
        addInput(pnlEdit, "New Password (Optional)", txtPass, gbc, 6);

        JPanel btnPanel = new JPanel();
        btnPanel.setOpaque(false);
        StyleHelper.styleButton(btnSave, StyleHelper.BTN_SUCCESS);
        StyleHelper.styleButton(btnCancel, StyleHelper.BTN_NEUTRAL);
        
        btnPanel.add(btnSave);
        btnPanel.add(btnCancel);
        
        gbc.gridy = 8; gbc.insets = new Insets(20, 0, 0, 0);
        pnlEdit.add(btnPanel, gbc);
    }

    private void addStat(JPanel p, String label, JLabel val, GridBagConstraints gbc, int y) {
        JLabel l = new JLabel(label);
        l.setForeground(Color.GRAY);
        l.setFont(StyleHelper.NORMAL_FONT);
        
        val.setForeground(Color.WHITE);
        val.setFont(new Font("SansSerif", Font.PLAIN, 18));
        
        gbc.gridy = y; p.add(l, gbc);
        gbc.gridy = y + 1; p.add(val, gbc);
    }

    private void addInput(JPanel p, String label, JTextField txt, GridBagConstraints gbc, int y) {
        JLabel l = new JLabel(label);
        l.setForeground(Color.GRAY);
        gbc.gridy = y; p.add(l, gbc);
        StyleHelper.styleDarkField(txt);
        txt.setPreferredSize(new Dimension(280, 40));
        gbc.gridy = y + 1; p.add(txt, gbc);
    }

    private JPanel createMiniCard(String title, JLabel val, Color color) {
        StyleHelper.RoundedPanel p = new StyleHelper.RoundedPanel(StyleHelper.DARK_BG_MAIN);
        p.setBorder(new EmptyBorder(10, 15, 10, 15));
        p.setLayout(new BorderLayout());
        
        JLabel t = new JLabel(title, SwingConstants.CENTER);
        t.setForeground(Color.GRAY);
        t.setFont(new Font("SansSerif", Font.PLAIN, 12));
        
        val.setForeground(color);
        val.setFont(new Font("SansSerif", Font.BOLD, 20));
        val.setHorizontalAlignment(SwingConstants.CENTER);
        
        p.add(t, BorderLayout.NORTH);
        p.add(val, BorderLayout.CENTER);
        return p;
    }
}