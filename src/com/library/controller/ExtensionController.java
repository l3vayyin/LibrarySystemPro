package com.library.controller;

import com.library.core.DatabaseHelper;
import com.library.view.ExtensionView;
import javax.swing.*;
import java.sql.*;
import java.util.Vector;

public class ExtensionController {
    private ExtensionView view;

    public ExtensionController(ExtensionView view) {
        this.view = view;
        this.view.setVisible(true);
        loadRequests();

        view.btnRefresh.addActionListener(e -> loadRequests());
        view.btnApprove.addActionListener(e -> processRequest(true));
        view.btnReject.addActionListener(e -> processRequest(false));
    }

    private void loadRequests() {
        view.model.setRowCount(0);
        try (Connection conn = DatabaseHelper.getConnection()) {
            String sql = "SELECT l.id, m.full_name, b.title, l.due_date, l.status " +
                         "FROM loans l " +
                         "JOIN members m ON l.member_id = m.id " +
                         "JOIN books b ON l.book_id = b.id " +
                         "WHERE l.status = 'Extension Requested'";
            
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                row.add(rs.getInt("id"));
                row.add(rs.getString("full_name"));
                row.add(rs.getString("title"));
                row.add(rs.getDate("due_date"));
                row.add("Need more time"); // Reason (dummy)
                row.add(rs.getString("status"));
                view.model.addRow(row);
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void processRequest(boolean approved) {
        int row = view.table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Please select a request.");
            return;
        }

        int loanId = (int) view.model.getValueAt(row, 0);

        try (Connection conn = DatabaseHelper.getConnection()) {
            if (approved) {
                // Add 7 days to Due Date and reset status
                String sql = "UPDATE loans SET due_date = DATE_ADD(due_date, INTERVAL 7 DAY), status = 'Borrowed' WHERE id = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, loanId);
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(view, "Extension Approved! (+7 Days added)");
            } else {
                // Just reset status to Borrowed
                String sql = "UPDATE loans SET status = 'Borrowed' WHERE id = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setInt(1, loanId);
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(view, "Extension Rejected.");
            }
            loadRequests();
        } catch (Exception e) { e.printStackTrace(); }
    }
}