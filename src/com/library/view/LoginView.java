package com.library.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginView extends JFrame {
    // Components for Controller to access
    public JTextField txtUser = new JTextField(20);
    public JPasswordField txtPass = new JPasswordField(20);
    public JButton btnLogin = new JButton("Login to Account");
    public JButton btnRegister = new JButton("Don't have an account? Sign up");

    public LoginView() {
        setTitle("Library System Login");
        setSize(1000, 650); // Wider format like the reference
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(1, 2)); // Split into two equal columns

        // --- LEFT PANEL (LOGIN FORM) ---
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(StyleHelper.DARK_BG_SECONDARY);
        leftPanel.setLayout(new GridBagLayout());
        leftPanel.setBorder(new EmptyBorder(40, 60, 40, 60));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 0, 10, 0); // Padding between elements
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        // 1. Header
        JLabel lblWelcome = new JLabel("Welcome back!");
        lblWelcome.setFont(StyleHelper.HEADLINE_FONT);
        lblWelcome.setForeground(StyleHelper.TEXT_WHITE);
        gbc.gridy = 0; gbc.insets = new Insets(0, 0, 30, 0); // Extra space below header
        leftPanel.add(lblWelcome, gbc);

        // 2. Username Field
        JLabel lblUser = new JLabel("Username");
        lblUser.setForeground(StyleHelper.TEXT_GREY);
        gbc.gridy = 1; gbc.insets = new Insets(10, 0, 5, 0);
        leftPanel.add(lblUser, gbc);
        
        StyleHelper.styleDarkField(txtUser);
        txtUser.putClientProperty("JTextField.placeholderText", "Enter your username"); // Placeholder text
        gbc.gridy = 2; gbc.insets = new Insets(0, 0, 15, 0);
        leftPanel.add(txtUser, gbc);

        // 3. Password Field
        JLabel lblPass = new JLabel("Password");
        lblPass.setForeground(StyleHelper.TEXT_GREY);
        gbc.gridy = 3; gbc.insets = new Insets(5, 0, 5, 0);
        leftPanel.add(lblPass, gbc);

        StyleHelper.styleDarkField(txtPass);
        txtPass.putClientProperty("JTextField.placeholderText", "Enter your password");
        gbc.gridy = 4; gbc.insets = new Insets(0, 0, 25, 0);
        leftPanel.add(txtPass, gbc);

        // 4. Login Button
        StyleHelper.stylePrimaryButton(btnLogin);
        gbc.gridy = 5; gbc.fill = GridBagConstraints.HORIZONTAL;
        leftPanel.add(btnLogin, gbc);

        // 5. Sign Up Link
        StyleHelper.styleLinkButton(btnRegister);
        gbc.gridy = 6; gbc.insets = new Insets(15, 0, 0, 0);
        gbc.fill = GridBagConstraints.NONE; // Don't stretch the link
        gbc.anchor = GridBagConstraints.CENTER;
        leftPanel.add(btnRegister, gbc);


        // --- RIGHT PANEL (GRAPHIC & TEXT) ---
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(StyleHelper.DARK_BG_MAIN);
        rightPanel.setLayout(new GridBagLayout());
        rightPanel.setBorder(new EmptyBorder(40, 40, 40, 40));

        // Graphic Text
        JLabel lblGraphicHeadline = new JLabel("<html><div style='text-align: center;'>Unlock Knowledge.<br>Empower Your Future.</div></html>");
        lblGraphicHeadline.setFont(StyleHelper.HEADLINE_FONT);
        lblGraphicHeadline.setForeground(StyleHelper.TEXT_WHITE);
        
        JLabel lblGraphicSubhead = new JLabel("<html><div style='text-align: center;'>Access thousands of resources with<br>our next-gen library system.</div></html>");
        lblGraphicSubhead.setFont(StyleHelper.SUBHEAD_FONT);
        lblGraphicSubhead.setForeground(StyleHelper.TEXT_GREY);

        // You can add an image label here later if you have a graphic
        // JLabel graphicLabel = new JLabel(new ImageIcon("path/to/your/image.png"));

        gbc.gridy = 0; gbc.insets = new Insets(0, 0, 20, 0);
        rightPanel.add(lblGraphicHeadline, gbc);
        gbc.gridy = 1;
        rightPanel.add(lblGraphicSubhead, gbc);


        // --- ADD PANELS TO FRAME ---
        add(leftPanel);
        add(rightPanel);
    }
}