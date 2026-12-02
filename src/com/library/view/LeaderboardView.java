package com.library.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LeaderboardView extends JFrame {
    public JTable tblTopBooks;
    public DefaultTableModel modelTopBooks;
    
    public JTable tblTopStudents;
    public DefaultTableModel modelTopStudents;
    
    public JButton btnClose = new JButton("Close");

    public LeaderboardView() {
        setTitle("Library Leaderboard");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        getContentPane().setBackground(StyleHelper.DARK_BG_MAIN);
        setLayout(new BorderLayout());

        // HEADER
        JLabel title = new JLabel("🏆 Library Hall of Fame 🏆", SwingConstants.CENTER);
        title.setFont(StyleHelper.HEADLINE_FONT);
        title.setForeground(new Color(218, 165, 32)); // Goldenrod (Slightly darker gold)
        title.setBorder(new EmptyBorder(20, 0, 10, 0));
        add(title, BorderLayout.NORTH);

        // MAIN CONTENT
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 30, 0));
        mainPanel.setBackground(StyleHelper.DARK_BG_MAIN);
        mainPanel.setBorder(new EmptyBorder(10, 30, 10, 30));

        // LEFT: BOOKS
        JPanel pnlBooks = new JPanel(new BorderLayout());
        pnlBooks.setBackground(StyleHelper.DARK_BG_SECONDARY);
        pnlBooks.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        JLabel lblBooks = new JLabel("🔥 Most Popular Books", SwingConstants.CENTER);
        lblBooks.setFont(StyleHelper.CARD_HEADER);
        // Slightly darker orange for better contrast
        lblBooks.setForeground(new Color(230, 81, 0)); 
        
        modelTopBooks = new DefaultTableModel(new String[]{"Rank", "Book Title", "Borrows"}, 0);
        tblTopBooks = new JTable(modelTopBooks);
        StyleHelper.styleTable(tblTopBooks);
        
        pnlBooks.add(lblBooks, BorderLayout.NORTH);
        pnlBooks.add(createDarkScrollPane(tblTopBooks), BorderLayout.CENTER);

        // RIGHT: STUDENTS
        JPanel pnlStudents = new JPanel(new BorderLayout());
        pnlStudents.setBackground(StyleHelper.DARK_BG_SECONDARY);
        pnlStudents.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        JLabel lblStudents = new JLabel("🥇 Top Readers", SwingConstants.CENTER);
        lblStudents.setFont(StyleHelper.CARD_HEADER);
        // Slightly darker green
        lblStudents.setForeground(new Color(39, 174, 96)); 
        
        modelTopStudents = new DefaultTableModel(new String[]{"Rank", "Student Name", "Books Read"}, 0);
        tblTopStudents = new JTable(modelTopStudents);
        StyleHelper.styleTable(tblTopStudents);
        
        pnlStudents.add(lblStudents, BorderLayout.NORTH);
        pnlStudents.add(createDarkScrollPane(tblTopStudents), BorderLayout.CENTER);

        mainPanel.add(pnlBooks);
        mainPanel.add(pnlStudents);
        add(mainPanel, BorderLayout.CENTER);
        
        // FOOTER WITH NOTES
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(StyleHelper.DARK_BG_MAIN);
        bottom.setBorder(new EmptyBorder(10, 30, 20, 30));

        JLabel lblNote = new JLabel("<html><center>" +
            "<span style='color:#DAA520;'>★ REWARDS & RULES ★</span><br>" +
            "<span style='color:#27AE60;'>Top 3 Students:</span> Get <b>+5 Extra Borrow Limit</b>!<br>" +
            "<span style='color:#E65100;'>Top 3 Books:</span> Require <b>Trust Score 10+</b> to borrow." +
            "</center></html>", SwingConstants.CENTER);
        lblNote.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblNote.setForeground(Color.LIGHT_GRAY);
        
        StyleHelper.styleButton(btnClose, StyleHelper.BTN_NEUTRAL);
        
        bottom.add(lblNote, BorderLayout.CENTER);
        bottom.add(btnClose, BorderLayout.SOUTH);
        add(bottom, BorderLayout.SOUTH);
    }

    // Helper to ensure scroll pane area is dark
    private JScrollPane createDarkScrollPane(JTable table) {
        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(StyleHelper.DARK_BG_SECONDARY);
        scroll.setBackground(StyleHelper.DARK_BG_SECONDARY);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        return scroll;
    }
}