package com.library.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RegisterView extends JFrame {
    // PUBLIC COMPONENTS (For Controller)
    public JTextField txtName = new JTextField(20);
    public JTextField txtPhone = new JTextField(20);
    public JTextField txtEmail = new JTextField(20);
    public JTextField txtUser = new JTextField(20);
    public JPasswordField txtPass = new JPasswordField(20);
    
    public JButton btnRegister = new JButton("Create Account");
    public JButton btnBack = new JButton("Already have an account? Login");

    public RegisterView() {
        setTitle("Create New Account");
        setSize(1100, 700); // Slightly wider for more fields
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(1, 2)); // Split: Left (Form) | Right (Graphic)

        // --- LEFT PANEL (FORM) ---
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(StyleHelper.DARK_BG_SECONDARY);
        leftPanel.setLayout(new GridBagLayout());
        leftPanel.setBorder(new EmptyBorder(40, 50, 40, 50));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 0, 8, 0); // Spacing between rows
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        // 1. Header
        JLabel lblHeader = new JLabel("Join Us!");
        lblHeader.setFont(StyleHelper.HEADLINE_FONT);
        lblHeader.setForeground(StyleHelper.TEXT_WHITE);
        gbc.gridy = 0; gbc.insets = new Insets(0, 0, 20, 0);
        leftPanel.add(lblHeader, gbc);

        // 2. Form Fields (Helper method to reduce code repetition)
        gbc.insets = new Insets(5, 0, 5, 0); // Reset insets
        
        addLabel(leftPanel, "Full Name", gbc, 1);
        addField(leftPanel, txtName, "Enter your full name", gbc, 2);
        
        addLabel(leftPanel, "Phone Number", gbc, 3);
        addField(leftPanel, txtPhone, "Enter phone number", gbc, 4);

        addLabel(leftPanel, "Email Address", gbc, 5);
        addField(leftPanel, txtEmail, "Enter email address", gbc, 6);

        addLabel(leftPanel, "Username", gbc, 7);
        addField(leftPanel, txtUser, "Choose a username", gbc, 8);

        addLabel(leftPanel, "Password", gbc, 9);
        addField(leftPanel, txtPass, "Create a password", gbc, 10);

        // 3. Register Button
        StyleHelper.stylePrimaryButton(btnRegister);
        gbc.gridy = 11; gbc.insets = new Insets(20, 0, 10, 0);
        leftPanel.add(btnRegister, gbc);

        // 4. Back to Login Link
        StyleHelper.styleLinkButton(btnBack);
        gbc.gridy = 12; gbc.insets = new Insets(0, 0, 0, 0);
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        leftPanel.add(btnBack, gbc);


        // --- RIGHT PANEL (GRAPHIC) ---
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(StyleHelper.DARK_BG_MAIN);
        rightPanel.setLayout(new GridBagLayout());
        
        JLabel lblGraphic = new JLabel("<html><div style='text-align: center;'>Start Your Journey.<br><span style='font-size: 14px; color: gray;'>Access thousands of books today.</span></div></html>");
        lblGraphic.setFont(StyleHelper.HEADLINE_FONT);
        lblGraphic.setForeground(StyleHelper.TEXT_WHITE);
        
        rightPanel.add(lblGraphic);

        // --- ASSEMBLE ---
        add(leftPanel);
        add(rightPanel);
    }

    // --- HELPER METHODS FOR CLEANER CODE ---
    private void addLabel(JPanel p, String text, GridBagConstraints gbc, int y) {
        JLabel l = new JLabel(text);
        l.setForeground(StyleHelper.TEXT_GREY);
        l.setFont(new Font("SansSerif", Font.PLAIN, 12));
        gbc.gridy = y;
        p.add(l, gbc);
    }

    private void addField(JPanel p, JTextField txt, String placeholder, GridBagConstraints gbc, int y) {
        StyleHelper.styleDarkField(txt);
        txt.putClientProperty("JTextField.placeholderText", placeholder);
        gbc.gridy = y;
        p.add(txt, gbc);
    }
}