package com.library.controller;

import com.library.core.DatabaseHelper;
import com.library.view.LeaderboardView;
import java.sql.*;

public class LeaderboardController {
    private LeaderboardView view;

    public LeaderboardController() {
        this.view = new LeaderboardView();
        loadData();
        view.setVisible(true);
        view.btnClose.addActionListener(e -> view.dispose());
    }

    private void loadData() {
        try (Connection conn = DatabaseHelper.getConnection()) {
            // 1. TOP BOOKS
            String sqlBooks = "SELECT b.title, COUNT(l.id) as count " +
                              "FROM loans l JOIN books b ON l.book_id = b.id " +
                              "GROUP BY l.book_id ORDER BY count DESC LIMIT 5";
            Statement stmt1 = conn.createStatement();
            ResultSet rs1 = stmt1.executeQuery(sqlBooks);
            int rank = 1;
            while (rs1.next()) {
                view.modelTopBooks.addRow(new Object[]{
                    "#" + rank++, 
                    rs1.getString("title"), 
                    rs1.getInt("count")
                });
            }

            // 2. TOP STUDENTS
            String sqlStudents = "SELECT m.full_name, COUNT(l.id) as count " +
                                 "FROM loans l JOIN members m ON l.member_id = m.id " +
                                 "GROUP BY l.member_id ORDER BY count DESC LIMIT 5";
            Statement stmt2 = conn.createStatement();
            ResultSet rs2 = stmt2.executeQuery(sqlStudents);
            rank = 1;
            while (rs2.next()) {
                view.modelTopStudents.addRow(new Object[]{
                    "#" + rank++, 
                    rs2.getString("full_name"), 
                    rs2.getInt("count")
                });
            }

        } catch (Exception e) { e.printStackTrace(); }
    }
}