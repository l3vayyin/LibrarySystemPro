package com.library.controller;

import com.library.core.*;
import com.library.view.LoanView;
import javax.swing.*;
import java.sql.*;
import java.util.Vector;

public class LoanController {
    private LoanView view;

    public LoanController(LoanView view) {
        this.view = view;
        this.view.setVisible(true);
        loadMyLoans();

        view.btnReturn.addActionListener(e -> returnBook());
        view.btnRequestExt.addActionListener(e -> requestExtension());
    }

    private void loadMyLoans() {
        view.model.setRowCount(0);
        try (Connection conn = DatabaseHelper.getConnection()) {
            String sql = "SELECT l.id, b.title, l.issue_date, l.due_date, l.status " +
                         "FROM loans l JOIN books b ON l.book_id = b.id " +
                         "WHERE l.member_id = ? AND l.return_date IS NULL";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Session.getInstance().getMemberId());
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getInt("id"));
                row.add(rs.getString("title"));
                row.add(rs.getDate("issue_date"));
                row.add(rs.getDate("due_date"));
                
                // Check if extension requested
                String status = rs.getString("status");
                if ("Extension Requested".equals(status)) row.add("Pending...");
                else row.add("None");

                row.add(status);
                view.model.addRow(row);
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void returnBook() {
        int row = view.table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Please select a book to return.");
            return;
        }
        int loanId = (int) view.model.getValueAt(row, 0);

        if (JOptionPane.showConfirmDialog(view, "Return this book?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try (Connection conn = DatabaseHelper.getConnection()) {
                // 1. Mark Loan as Returned
                PreparedStatement stmt = conn.prepareStatement("UPDATE loans SET return_date=CURDATE(), status='Returned' WHERE id=?");
                stmt.setInt(1, loanId);
                stmt.executeUpdate();

                // 2. Mark Book as Available
                PreparedStatement bookStmt = conn.prepareStatement("UPDATE books SET status='Available' WHERE id=(SELECT book_id FROM loans WHERE id=?)");
                bookStmt.setInt(1, loanId);
                bookStmt.executeUpdate();

                JOptionPane.showMessageDialog(view, "Book Returned Successfully!");
                loadMyLoans();
            } catch (Exception e) { e.printStackTrace(); }
        }
    }

    private void requestExtension() {
        int row = view.table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Please select a book.");
            return;
        }
        
        String status = (String) view.model.getValueAt(row, 5); // Status col
        if ("Extension Requested".equals(status)) {
            JOptionPane.showMessageDialog(view, "You have already requested an extension for this book.");
            return;
        }

        int loanId = (int) view.model.getValueAt(row, 0);
        
        try (Connection conn = DatabaseHelper.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement("UPDATE loans SET status='Extension Requested' WHERE id=?");
            stmt.setInt(1, loanId);
            stmt.executeUpdate();
            JOptionPane.showMessageDialog(view, "Extension Requested! Waiting for Admin approval.");
            loadMyLoans();
        } catch (Exception e) { e.printStackTrace(); }
    }
}