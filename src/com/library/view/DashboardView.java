package com.library.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class DashboardView extends JFrame {
    public JButton btnBooks = new JButton();
    public JButton btnProfile = new JButton();
    public JButton btnLogout = new JButton("Logout");
    
    // Student
    public JButton btnMyLoans = new JButton();
    public JButton btnHistory = new JButton();
    public JButton btnLeaderboard = new JButton(); // --- NEW BUTTON ---
    
    // Admin
    public JButton btnMembers = new JButton();
    public JButton btnReports = new JButton();
    public JButton btnLoanRegistry = new JButton();
    public JButton btnExtRequests = new JButton();
    public JButton btnManageLoans = btnLoanRegistry; 

    // Sidebar
    public JButton btnSideHome = new JButton("🏠");
    public JButton btnSideBooks = new JButton("📚");
    public JButton btnSideProfile = new JButton("👤");
    public JButton btnSideLogout = new JButton("🚪");

    // Labels
    public JLabel lblTrustScore = new JLabel("100");
    public JLabel lblBookLimit = new JLabel("2");

    public DashboardView(boolean isAdmin, String username) {
        setTitle("Library Dashboard");
        setSize(1250, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setBackground(StyleHelper.DARK_BG_SECONDARY);
        sidebar.setPreferredSize(new Dimension(80, getHeight()));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(20, 0, 20, 0));

        sidebar.add(createSidebarBtn(btnSideHome));
        sidebar.add(Box.createVerticalStrut(20));
        sidebar.add(createSidebarBtn(btnSideBooks));
        sidebar.add(Box.createVerticalStrut(20));
        sidebar.add(createSidebarBtn(btnSideProfile));
        sidebar.add(Box.createVerticalGlue()); 
        sidebar.add(createSidebarBtn(btnSideLogout));
        
        // MAIN
        JPanel mainContent = new JPanel(new BorderLayout());
        mainContent.setBackground(StyleHelper.DARK_BG_MAIN);
        mainContent.setBorder(new EmptyBorder(30, 40, 30, 40));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("Welcome, " + username.toUpperCase());
        title.setFont(StyleHelper.HEADER_FONT);
        title.setForeground(StyleHelper.TEXT_WHITE);
        
        StyleHelper.styleButton(btnLogout, StyleHelper.BTN_DANGER);
        btnLogout.setForeground(Color.WHITE);

        header.add(title, BorderLayout.WEST);
        header.add(btnLogout, BorderLayout.EAST);
        mainContent.add(header, BorderLayout.NORTH);

        // GRID
        JPanel gridPanel = new JPanel(new GridLayout(2, 3, 20, 20));
        gridPanel.setOpaque(false);
        gridPanel.setBorder(new EmptyBorder(30, 0, 0, 0));

        // Common Button
        gridPanel.add(createModernCard("Library Books", "Browse Collection", new Color(65, 88, 208), btnBooks));

        if (isAdmin) {
            gridPanel.add(createModernCard("Members", "Manage Students", new Color(46, 204, 113), btnMembers));
            gridPanel.add(createModernCard("Reports", "Analytics & PDF", new Color(231, 76, 60), btnReports));
            gridPanel.add(createModernCard("Loan Registry", "Search Logs", new Color(155, 89, 182), btnLoanRegistry));
            gridPanel.add(createModernCard("Extension Requests", "Approve/Reject", new Color(22, 160, 133), btnExtRequests));
            gridPanel.add(createModernCard("Leaderboard", "Hall of Fame", new Color(255, 167, 38), btnLeaderboard)); // Added for Admin too
        } else {
            gridPanel.add(createModernCard("My Profile", "Edit Details", new Color(243, 156, 18), btnProfile));
            gridPanel.add(createModernCard("Active Loans", "Returns & Ext.", new Color(46, 204, 113), btnMyLoans));
            gridPanel.add(createModernCard("History", "Past Logs", new Color(155, 89, 182), btnHistory));
            
            // --- NEW: LEADERBOARD CARD ---
            gridPanel.add(createModernCard("Leaderboard", "Top Books & Students", new Color(255, 87, 34), btnLeaderboard));
            // -----------------------------
            
            gridPanel.add(new JLabel("")); // Empty slot filler
        }

        mainContent.add(gridPanel, BorderLayout.CENTER);

        // RIGHT PANEL
        JPanel rightContainer = new JPanel(new BorderLayout());
        rightContainer.setBackground(StyleHelper.DARK_BG_MAIN);
        rightContainer.setBorder(new EmptyBorder(20, 0, 20, 20));

        StyleHelper.RoundedPanel rightPanel = new StyleHelper.RoundedPanel(Color.BLACK);
        rightPanel.setPreferredSize(new Dimension(280, getHeight()));
        rightPanel.setLayout(new BorderLayout());
        rightPanel.setBorder(new EmptyBorder(30, 20, 30, 20));
        
        JLabel lblStatHeader = new JLabel("Your Stats");
        lblStatHeader.setFont(StyleHelper.CARD_HEADER);
        lblStatHeader.setForeground(Color.WHITE);
        lblStatHeader.setHorizontalAlignment(SwingConstants.CENTER);
        
        JPanel statsBox = new JPanel(new GridLayout(4, 1, 10, 10));
        statsBox.setOpaque(false);
        statsBox.setBorder(new EmptyBorder(30, 0, 0, 0));
        
        if (!isAdmin) {
            statsBox.add(createStatRow("Trust Score", lblTrustScore));
            statsBox.add(createStatRow("Borrow Limit", lblBookLimit));
        } else {
            statsBox.add(createStatRow("System Status", new JLabel("Online")));
            statsBox.add(createStatRow("Admin Mode", new JLabel("Active")));
        }

        rightPanel.add(lblStatHeader, BorderLayout.NORTH);
        rightPanel.add(statsBox, BorderLayout.CENTER);
        rightContainer.add(rightPanel, BorderLayout.CENTER);

        add(sidebar, BorderLayout.WEST);
        add(mainContent, BorderLayout.CENTER);
        add(rightContainer, BorderLayout.EAST);
    }

    private JButton createSidebarBtn(JButton btn) {
        btn.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));
        btn.setForeground(Color.GRAY);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) { btn.setForeground(StyleHelper.BTN_SUCCESS); }
            public void mouseExited(java.awt.event.MouseEvent evt) { btn.setForeground(Color.GRAY); }
        });
        return btn;
    }

    private JPanel createModernCard(String title, String sub, Color color, JButton actionBtn) {
        StyleHelper.RoundedPanel card = new StyleHelper.RoundedPanel(color);
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(25, 25, 25, 25));
        
        JLabel lblTitle = new JLabel("<html>"+title+"</html>"); 
        lblTitle.setFont(StyleHelper.CARD_HEADER);
        lblTitle.setForeground(Color.WHITE);
        
        JLabel lblSub = new JLabel(sub);
        lblSub.setFont(StyleHelper.SUBTITLE_FONT);
        lblSub.setForeground(new Color(255,255,255, 180));
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setOpaque(false);
        textPanel.add(lblTitle);
        textPanel.add(lblSub);
        
        card.add(textPanel, BorderLayout.CENTER);
        StyleHelper.makeCardClickable(card, actionBtn, color);
        return card;
    }

    private JPanel createStatRow(String label, JLabel valueLabel) {
        StyleHelper.RoundedPanel row = new StyleHelper.RoundedPanel(StyleHelper.DARK_BG_SECONDARY);
        row.setLayout(new BorderLayout());
        row.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        JLabel l = new JLabel(label);
        l.setForeground(Color.GRAY);
        valueLabel.setForeground(StyleHelper.BTN_SUCCESS);
        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        
        row.add(l, BorderLayout.WEST);
        row.add(valueLabel, BorderLayout.EAST);
        return row;
    }
}