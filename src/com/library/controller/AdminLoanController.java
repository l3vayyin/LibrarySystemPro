package com.library.controller;

import com.library.core.DatabaseHelper;
import com.library.view.AdminLoanView;
import javax.swing.*;
import java.sql.*;
import java.util.Vector;

public class AdminLoanController {
    private AdminLoanView view;

    public AdminLoanController(AdminLoanView view) {
        this.view = view;
        this.view.setVisible(true);
        loadLoans(); // Load data on start

        // Listeners
        view.btnFilter.addActionListener(e -> loadLoans());
        view.btnReset.addActionListener(e -> resetFilters());
        view.btnReturn.addActionListener(e -> returnBook());
        view.btnHistory.addActionListener(e -> loadLoans()); // Reload when toggled
    }

    private void loadLoans() {
        view.model.setRowCount(0);
        String search = view.txtSearch.getText().trim();
        String month = (String) view.cmbMonth.getSelectedItem();
        String year = (String) view.cmbYear.getSelectedItem(); // NEW
        boolean showHistory = view.btnHistory.isSelected();    // NEW

        // BASE QUERY
        StringBuilder sql = new StringBuilder(
            "SELECT l.id, m.full_name, b.title, l.issue_date, l.due_date, l.return_date, l.status " +
            "FROM loans l " +
            "JOIN members m ON l.member_id = m.id " +
            "JOIN books b ON l.book_id = b.id " +
            "WHERE 1=1 " // Helper for appending ANDs
        );

        // 1. FILTER: ACTIVE ONLY?
        if (!showHistory) {
            sql.append("AND l.return_date IS NULL ");
        }

        // 2. FILTER: SEARCH TEXT
        if (!search.isEmpty()) {
            sql.append("AND (m.full_name LIKE '%").append(search).append("%' OR b.title LIKE '%").append(search).append("%') ");
        }

        // 3. FILTER: MONTH
        if (!"All Months".equals(month)) {
            sql.append("AND MONTH(l.issue_date) = ").append(Integer.parseInt(month)).append(" ");
        }
        
        // 4. FILTER: YEAR
        if (!"All Years".equals(year)) {
            sql.append("AND YEAR(l.issue_date) = ").append(Integer.parseInt(year)).append(" ");
        }

        sql.append("ORDER BY l.issue_date DESC");

        try (Connection conn = DatabaseHelper.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql.toString())) {

            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getInt("id"));
                row.add(rs.getString("full_name"));
                row.add(rs.getString("title"));
                row.add(rs.getDate("issue_date"));
                row.add(rs.getDate("due_date"));
                
                Date retDate = rs.getDate("return_date");
                row.add(retDate == null ? "-" : retDate);
                row.add(rs.getString("status"));
                view.model.addRow(row);
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void resetFilters() {
        view.txtSearch.setText("");
        view.cmbMonth.setSelectedIndex(0);
        view.cmbYear.setSelectedIndex(0);
        view.btnHistory.setSelected(false); // Reset to Active Only
        view.btnHistory.setText("Show History");
        view.btnHistory.setBackground(com.library.view.StyleHelper.DARK_BG_SECONDARY);
        view.btnHistory.setForeground(com.library.view.StyleHelper.TEXT_GREY);
        loadLoans();
    }

    private void returnBook() {
        int row = view.table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Please select a loan to return.");
            return;
        }

        int loanId = (int) view.model.getValueAt(row, 0); // ID is hidden but accessible
        String status = (String) view.model.getValueAt(row, 6);

        if ("Returned".equals(status)) {
            JOptionPane.showMessageDialog(view, "Book already returned.");
            return;
        }

        try (Connection conn = DatabaseHelper.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement("UPDATE loans SET return_date=CURDATE(), status='Returned' WHERE id=?");
            stmt.setInt(1, loanId);
            stmt.executeUpdate();
            
            // Also update book status to Available
            // (Ideally this should be a trigger or transaction, but this works for simple apps)
            PreparedStatement bookStmt = conn.prepareStatement(
                "UPDATE books SET status='Available' WHERE id=(SELECT book_id FROM loans WHERE id=?)");
            bookStmt.setInt(1, loanId);
            bookStmt.executeUpdate();

            JOptionPane.showMessageDialog(view, "Book Returned Successfully!");
            loadLoans();
        } catch (Exception e) { e.printStackTrace(); }
    }
}