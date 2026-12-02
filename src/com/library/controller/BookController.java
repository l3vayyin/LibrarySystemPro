package com.library.controller;

import com.library.core.*;
import com.library.view.*;
import javax.swing.*;
import java.awt.Color;
import java.sql.*;
import java.util.Vector;

public class BookController {
    private BookView view;
    
    // PAGINATION VARIABLES
    private int currentPage = 1;
    private final int ROWS_PER_PAGE = 15; // Show 15 books per page
    private int totalPages = 1;

    public BookController(BookView view) {
        this.view = view;
        this.view.setVisible(true);
        loadBooks(); // Loads Page 1 by default

        // Listeners
        view.btnSearch.addActionListener(e -> {
            currentPage = 1; // Reset to page 1 on new search
            loadBooks();
        });
        view.btnBorrow.addActionListener(e -> borrowBook());
        
        // PAGINATION LISTENERS
        view.btnPrev.addActionListener(e -> {
            if (currentPage > 1) {
                currentPage--;
                loadBooks();
            }
        });
        
        view.btnNext.addActionListener(e -> {
            if (currentPage < totalPages) {
                currentPage++;
                loadBooks();
            }
        });

        // Admin Actions
        if (view.btnAdd != null) view.btnAdd.addActionListener(e -> addBook());
        if (view.btnEdit != null) view.btnEdit.addActionListener(e -> editBook());
        if (view.btnDelete != null) view.btnDelete.addActionListener(e -> deleteBook());
    }

    private void loadBooks() {
        view.model.setRowCount(0);
        String search = view.txtSearch.getText().trim();
        String genre = (String) view.cmbGenre.getSelectedItem();

        // 1. BUILD WHERE CLAUSE
        StringBuilder whereClause = new StringBuilder(" WHERE 1=1 ");
        if (!search.isEmpty()) {
            whereClause.append("AND (title LIKE '%").append(search).append("%' OR author LIKE '%").append(search).append("%') ");
        }
        if (genre != null && !"All Genres".equals(genre)) {
            whereClause.append("AND genre = '").append(genre).append("' ");
        }

        try (Connection conn = DatabaseHelper.getConnection()) {
            // 2. COUNT TOTAL RECORDS (To calculate Total Pages)
            Statement countStmt = conn.createStatement();
            ResultSet countRs = countStmt.executeQuery("SELECT COUNT(*) FROM books" + whereClause.toString());
            int totalRecords = 0;
            if (countRs.next()) totalRecords = countRs.getInt(1);
            
            // Calculate Total Pages
            totalPages = (int) Math.ceil((double) totalRecords / ROWS_PER_PAGE);
            if (totalPages == 0) totalPages = 1;

            // Update Label & Buttons
            view.lblPage.setText("Page " + currentPage + " of " + totalPages);
            view.btnPrev.setEnabled(currentPage > 1);
            view.btnNext.setEnabled(currentPage < totalPages);

            // 3. GET TOP 3 BOOKS (For Ranking)
            java.util.List<Integer> topIds = new java.util.ArrayList<>();
            String sqlTop = "SELECT book_id FROM (SELECT book_id, COUNT(*) as c FROM loans GROUP BY book_id ORDER BY c DESC LIMIT 3) as top";
            ResultSet rsTop = conn.createStatement().executeQuery(sqlTop);
            while(rsTop.next()) topIds.add(rsTop.getInt("book_id"));

            // 4. FETCH DATA FOR CURRENT PAGE (LIMIT & OFFSET)
            int offset = (currentPage - 1) * ROWS_PER_PAGE;
            
            // SQL: SELECT ... LIMIT 15 OFFSET 0
            String dataSql = "SELECT * FROM books" + whereClause.toString() + " LIMIT " + ROWS_PER_PAGE + " OFFSET " + offset;
            
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(dataSql);

            while (rs.next()) {
                int id = rs.getInt("id");
                
                // Determine Rank
                int rank = 0;
                if (topIds.size() > 0 && topIds.get(0) == id) rank = 1;
                else if (topIds.size() > 1 && topIds.get(1) == id) rank = 2;
                else if (topIds.size() > 2 && topIds.get(2) == id) rank = 3;

                Vector<Object> row = new Vector<>();
                row.add(id);
                row.add(rs.getString("title"));
                row.add(rs.getString("author"));
                row.add(rs.getString("genre"));
                try { row.add(rs.getString("location")); } catch (SQLException e) { row.add("Main Stack"); }
                row.add(rs.getString("status"));
                row.add(rank); // Hidden Rank
                
                view.model.addRow(row);
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void borrowBook() {
        int row = view.table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Please select a book to borrow.");
            return;
        }

        int bookId = (int) view.model.getValueAt(row, 0); 
        String title = (String) view.model.getValueAt(row, 1);
        String location = (String) view.model.getValueAt(row, 4); 
        String status = (String) view.model.getValueAt(row, 5);   

        if (!"Available".equals(status)) {
            JOptionPane.showMessageDialog(view, "This book is currently unavailable.");
            return;
        }

        if (isPopularBook(bookId)) {
            int myScore = getMyTrustScore();
            if (myScore < 10) {
                JOptionPane.showMessageDialog(view, 
                    "<html><body style='width: 250px'>" +
                    "<h3 style='color:red;'>Restricted Item!</h3>" +
                    "<p>This is a <b>Top 3 Popular Book</b>.</p>" +
                    "<p>Required Trust Score: <b>10</b></p>" +
                    "<p>Your Trust Score: <b>" + myScore + "</b></p>" +
                    "</body></html>", 
                    "Low Trust Score", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        if (!checkBorrowLimit()) return;

        String message = "<html><body style='width: 300px'>" +
                         "<h3>Confirm Borrow Request</h3>" +
                         "<p><b>Book:</b> " + title + "</p>" +
                         "<p><b>Location:</b> <span style='color:#2980b9; font-weight:bold;'>" + location + "</span></p>" +
                         "<br><p><i>*Please collect this book from the location above within 24 hours.</i></p>" +
                         "</body></html>";

        int confirm = JOptionPane.showConfirmDialog(view, message, "Confirm Borrow", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            performBorrow(bookId);
        }
    }

    private void performBorrow(int bookId) {
        try (Connection conn = DatabaseHelper.getConnection()) {
            String sql = "INSERT INTO loans (member_id, book_id, issue_date, due_date, status) VALUES (?, ?, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 7 DAY), 'Borrowed')";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Session.getInstance().getMemberId());
            stmt.setInt(2, bookId);
            stmt.executeUpdate();

            PreparedStatement update = conn.prepareStatement("UPDATE books SET status = 'Borrowed' WHERE id = ?");
            update.setInt(1, bookId);
            update.executeUpdate();

            JOptionPane.showMessageDialog(view, "Success! Please go to the shelf to collect your book.");
            loadBooks();
        } catch (Exception e) { 
            e.printStackTrace();
            JOptionPane.showMessageDialog(view, "System Error: Could not borrow book.");
        }
    }

    private boolean checkBorrowLimit() {
        int currentLoans = 0;
        int score = getMyTrustScore();
        int calculatedLimit = 2 + (score / 10);
        boolean isTop = isTopStudent();
        if (isTop) calculatedLimit += 5; 

        try (Connection conn = DatabaseHelper.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement("SELECT COUNT(*) FROM loans WHERE member_id=? AND status='Borrowed'");
            stmt.setInt(1, Session.getInstance().getMemberId());
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) currentLoans = rs.getInt(1);
        } catch (Exception e) { e.printStackTrace(); }

        if (currentLoans >= calculatedLimit) {
            String msg = "<html><body style='width: 300px'>" +
                         "<h3 style='color:red'>Borrowing Limit Reached!</h3>" +
                         "<p><b>Your Limit:</b> " + calculatedLimit + " books</p>" +
                         "<p><b>Active Loans:</b> " + currentLoans + " books</p>" +
                         "<hr>" +
                         "<p><i>Tip: Increase your Trust Score to " + ((score/10 + 1) * 10) + " to unlock another slot!</i></p>" +
                         (isTop ? "<p style='color:green'>(Includes Top 3 Bonus!)</p>" : "") +
                         "</body></html>";
            JOptionPane.showMessageDialog(view, msg, "Limit Reached", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private int getMyTrustScore() {
        try (Connection conn = DatabaseHelper.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement("SELECT trust_score FROM members WHERE id=?");
            stmt.setInt(1, Session.getInstance().getMemberId());
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {}
        return 0; 
    }

    private boolean isPopularBook(int bookId) {
        try (Connection conn = DatabaseHelper.getConnection()) {
            String sql = "SELECT book_id FROM (SELECT book_id, COUNT(*) as c FROM loans GROUP BY book_id ORDER BY c DESC LIMIT 3) as top_books";
            ResultSet rs = conn.createStatement().executeQuery(sql);
            while(rs.next()) {
                if (rs.getInt("book_id") == bookId) return true;
            }
        } catch (Exception e) {}
        return false;
    }

    private boolean isTopStudent() {
        try (Connection conn = DatabaseHelper.getConnection()) {
            String sql = "SELECT member_id FROM (SELECT member_id, COUNT(*) as c FROM loans GROUP BY member_id ORDER BY c DESC LIMIT 3) as top_students";
            ResultSet rs = conn.createStatement().executeQuery(sql);
            while(rs.next()) {
                if (rs.getInt("member_id") == Session.getInstance().getMemberId()) return true;
            }
        } catch (Exception e) {}
        return false;
    }

    // --- ADMIN CRUD ---
    private void addBook() {
        JTextField tTitle = new JTextField();
        JTextField tAuthor = new JTextField();
        JTextField tIsbn = new JTextField();
        JTextField tLoc = new JTextField("Main Stack - Shelf A");
        JComboBox<String> cGenre = new JComboBox<>(new String[]{"Fiction", "Sci-Fi", "Fantasy", "Education", "History", "Biography", "Self-Help", "Horror"});
        
        Object[] message = { "Title:", tTitle, "Author:", tAuthor, "ISBN:", tIsbn, "Genre:", cGenre, "Location:", tLoc };

        if (JOptionPane.showConfirmDialog(view, message, "Add New Book", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            try (Connection conn = DatabaseHelper.getConnection()) {
                String sql = "INSERT INTO books (title, author, genre, isbn, status, location) VALUES (?, ?, ?, ?, 'Available', ?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, tTitle.getText()); stmt.setString(2, tAuthor.getText()); stmt.setString(3, (String) cGenre.getSelectedItem());
                stmt.setString(4, tIsbn.getText()); stmt.setString(5, tLoc.getText());
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(view, "Book Added!");
                loadBooks();
            } catch (Exception e) { e.printStackTrace(); }
        }
    }
    
    private void editBook() {
        int row = view.table.getSelectedRow();
        if (row == -1) return;
        int id = (int) view.model.getValueAt(row, 0);
        String oldTitle = (String) view.model.getValueAt(row, 1);
        String oldAuthor = (String) view.model.getValueAt(row, 2);
        String oldLoc = (String) view.model.getValueAt(row, 4);
        
        JTextField tTitle = new JTextField(oldTitle); JTextField tAuthor = new JTextField(oldAuthor); JTextField tLoc = new JTextField(oldLoc);
        Object[] message = {"Title:", tTitle, "Author:", tAuthor, "Location:", tLoc};
        
        if (JOptionPane.showConfirmDialog(view, message, "Edit Book", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
            try (Connection conn = DatabaseHelper.getConnection()) {
                PreparedStatement stmt = conn.prepareStatement("UPDATE books SET title=?, author=?, location=? WHERE id=?");
                stmt.setString(1, tTitle.getText()); stmt.setString(2, tAuthor.getText()); stmt.setString(3, tLoc.getText()); stmt.setInt(4, id);
                stmt.executeUpdate();
                loadBooks();
            } catch (Exception e) { e.printStackTrace(); }
        }
    }

    private void deleteBook() {
        int row = view.table.getSelectedRow();
        if (row == -1) return;
        int id = (int) view.model.getValueAt(row, 0);
        if (JOptionPane.showConfirmDialog(view, "Delete this book?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try (Connection conn = DatabaseHelper.getConnection()) {
                PreparedStatement stmt = conn.prepareStatement("DELETE FROM books WHERE id=?");
                stmt.setInt(1, id);
                stmt.executeUpdate();
                loadBooks();
            } catch (Exception e) { e.printStackTrace(); }
        }
    }
}