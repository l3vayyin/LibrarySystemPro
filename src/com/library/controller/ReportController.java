package com.library.controller;

import com.library.core.DatabaseHelper;
import com.library.view.ReportView;
import javax.swing.*;
import java.sql.*;
import java.util.Vector;
import java.util.Calendar;

public class ReportController {
    private ReportView view;

    public ReportController() {
        this.view = new ReportView();
        this.view.setVisible(true);
        loadDashboardStats();
        loadTransactionLog();
        loadRankings(); // NEW: Load the leaderboards
        
        view.btnRefresh.addActionListener(e -> {
            loadDashboardStats();
            loadTransactionLog();
            loadRankings();
        });
        view.btnExport.addActionListener(e -> view.printPDF());
    }

    private void loadDashboardStats() {
        try (Connection conn = DatabaseHelper.getConnection()) {
            view.lblBooks.setText(getCount(conn, "SELECT COUNT(*) FROM books"));
            view.lblMembers.setText(getCount(conn, "SELECT COUNT(*) FROM members"));
            view.lblActive.setText(getCount(conn, "SELECT COUNT(*) FROM loans WHERE status='Borrowed'"));
            view.lblOverdue.setText(getCount(conn, "SELECT COUNT(*) FROM loans WHERE due_date < CURDATE() AND status='Borrowed'"));
            
            int currentYear = Calendar.getInstance().get(Calendar.YEAR);
            String sql = "SELECT MONTH(issue_date) as m, COUNT(*) as c FROM loans WHERE YEAR(issue_date) = ? GROUP BY MONTH(issue_date)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, currentYear);
            ResultSet rs = stmt.executeQuery();
            
            int[] monthlyData = new int[12]; 
            while(rs.next()) {
                int monthIndex = rs.getInt("m") - 1;
                if(monthIndex >= 0 && monthIndex < 12) monthlyData[monthIndex] = rs.getInt("c");
            }
            view.updateGraph(monthlyData);
        } catch (Exception e) { e.printStackTrace(); }
    }

    // --- NEW: LOGIC FOR LEADERBOARDS ---
    private void loadRankings() {
        view.modelTopBooks.setRowCount(0);
        view.modelTopStudents.setRowCount(0);

        try (Connection conn = DatabaseHelper.getConnection()) {
            // 1. Top Books
            String sqlBooks = "SELECT b.title, COUNT(l.id) as count FROM loans l JOIN books b ON l.book_id = b.id GROUP BY l.book_id ORDER BY count DESC LIMIT 5";
            Statement stmt1 = conn.createStatement();
            ResultSet rs1 = stmt1.executeQuery(sqlBooks);
            while(rs1.next()) {
                view.modelTopBooks.addRow(new Object[]{rs1.getString("title"), rs1.getInt("count")});
            }

            // 2. Top Students
            String sqlStudents = "SELECT m.full_name, COUNT(l.id) as count FROM loans l JOIN members m ON l.member_id = m.id GROUP BY l.member_id ORDER BY count DESC LIMIT 5";
            Statement stmt2 = conn.createStatement();
            ResultSet rs2 = stmt2.executeQuery(sqlStudents);
            while(rs2.next()) {
                view.modelTopStudents.addRow(new Object[]{rs2.getString("full_name"), rs2.getInt("count")});
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void loadTransactionLog() {
        view.model.setRowCount(0);
        String year = (String) view.cmbYear.getSelectedItem();
        String month = (String) view.cmbMonth.getSelectedItem();
        
        StringBuilder sql = new StringBuilder(
            "SELECT l.id, m.full_name, b.title, l.issue_date, l.return_date, l.status " +
            "FROM loans l JOIN members m ON l.member_id = m.id JOIN books b ON l.book_id = b.id WHERE 1=1 "
        );

        if (!"All Years".equals(year)) sql.append("AND YEAR(l.issue_date) = ").append(Integer.parseInt(year)).append(" ");
        if (!"All Months".equals(month)) sql.append("AND MONTH(l.issue_date) = ").append(Integer.parseInt(month)).append(" ");
        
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
                row.add(rs.getDate("return_date"));
                row.add(rs.getString("status"));
                view.model.addRow(row);
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    private String getCount(Connection conn, String sql) throws SQLException {
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return String.valueOf(rs.getInt(1));
        }
        return "0";
    }
}