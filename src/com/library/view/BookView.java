package com.library.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class BookView extends JFrame {
    public JTable table;
    public DefaultTableModel model;
    
    public JTextField txtSearch = new JTextField(20);
    public JComboBox<String> cmbGenre = new JComboBox<>(new String[]{"All Genres", "Fiction", "Sci-Fi", "Fantasy", "Education", "History", "Biography", "Self-Help", "Horror"});
    public JButton btnSearch = new JButton("Search");
    
    public JButton btnBorrow = new JButton("Borrow Selected");
    public JButton btnAdd = new JButton("Add Book");
    public JButton btnEdit = new JButton("Edit Book");
    public JButton btnDelete = new JButton("Delete");
    public JButton btnPrev = new JButton("<");
    public JButton btnNext = new JButton(">");
    public JLabel lblPage = new JLabel("Page 1");

    public BookView(boolean isAdmin) {
        setTitle("Library Inventory");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        getContentPane().setBackground(StyleHelper.DARK_BG_MAIN);
        setLayout(new BorderLayout());

        // TOP
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        topPanel.setBackground(StyleHelper.DARK_BG_MAIN);
        topPanel.setBorder(new EmptyBorder(10, 20, 0, 20));
        
        JLabel lblSearch = new JLabel("Search:"); lblSearch.setForeground(StyleHelper.TEXT_GREY);
        StyleHelper.styleDarkField(txtSearch);
        StyleHelper.styleComboBox(cmbGenre);
        StyleHelper.styleButton(btnSearch, StyleHelper.BTN_PRIMARY);
        topPanel.add(lblSearch); topPanel.add(txtSearch); topPanel.add(cmbGenre); topPanel.add(btnSearch);
        add(topPanel, BorderLayout.NORTH);

        // TABLE WITH CUSTOM RENDERER
        String[] cols = {"ID", "Title", "Author", "Genre", "Location", "Status", "Rank"}; 
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, col);
                
                int modelRow = table.convertRowIndexToModel(row);
                int rank = (int) model.getValueAt(modelRow, 6); // Column 6 is Rank

                if (!isSelected) {
                    if (rank == 1) c.setBackground(StyleHelper.RANK_GOLD);
                    else if (rank == 2) c.setBackground(StyleHelper.RANK_SILVER);
                    else if (rank == 3) c.setBackground(StyleHelper.RANK_BRONZE);
                    else c.setBackground(StyleHelper.DARK_BG_SECONDARY);
                } else {
                    c.setBackground(StyleHelper.BTN_PRIMARY);
                }
                setForeground(Color.WHITE);
                return c;
            }
        });
        
        table.setGridColor(new Color(80, 80, 80));
        table.setRowHeight(30);
        table.setFont(StyleHelper.NORMAL_FONT);
        table.setShowVerticalLines(false);
        table.getTableHeader().setBackground(new Color(60,60,60));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(StyleHelper.BUTTON_FONT);

        table.removeColumn(table.getColumnModel().getColumn(0)); // Hide ID
        table.removeColumn(table.getColumnModel().getColumn(5)); // Hide Rank (which became 5th visual col)
        
        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(StyleHelper.DARK_BG_MAIN);
        scroll.setBackground(StyleHelper.DARK_BG_MAIN);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        add(scroll, BorderLayout.CENTER);

        // BOTTOM
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(StyleHelper.DARK_BG_SECONDARY);
        bottomPanel.setBorder(new EmptyBorder(10, 20, 10, 20));
        JPanel leftActions = new JPanel(new FlowLayout(FlowLayout.LEFT)); leftActions.setOpaque(false);
        if (isAdmin) {
             StyleHelper.styleButton(btnAdd, StyleHelper.BTN_SUCCESS);
             StyleHelper.styleButton(btnEdit, StyleHelper.BTN_PRIMARY);
             StyleHelper.styleButton(btnDelete, StyleHelper.BTN_DANGER);
             leftActions.add(btnAdd); leftActions.add(btnEdit); leftActions.add(btnDelete);
        } else {
             StyleHelper.styleButton(btnBorrow, StyleHelper.BTN_SUCCESS);
             btnBorrow.setText("Borrow & Collect");
             leftActions.add(btnBorrow);
        }
        JPanel rightPage = new JPanel(new FlowLayout(FlowLayout.RIGHT)); rightPage.setOpaque(false);
        styleNavButton(btnPrev); styleNavButton(btnNext);
        lblPage.setForeground(StyleHelper.TEXT_WHITE); lblPage.setFont(new Font("SansSerif", Font.BOLD, 14));
        rightPage.add(btnPrev); rightPage.add(lblPage); rightPage.add(btnNext);
        bottomPanel.add(leftActions, BorderLayout.WEST); bottomPanel.add(rightPage, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    private void styleNavButton(JButton b) {
        b.setContentAreaFilled(false);
        b.setForeground(StyleHelper.BTN_PRIMARY);
        b.setFont(new Font("SansSerif", Font.BOLD, 18));
        b.setBorder(null);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}