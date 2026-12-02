package com.library.controller;

import com.library.core.*;
import com.library.view.*;
import javax.swing.*;
import java.awt.Color;
import java.sql.*;

public class AuthController {
    private LoginView view;

    public AuthController(LoginView view) {
        this.view = view;
        view.btnLogin.addActionListener(e -> login());
        view.btnRegister.addActionListener(e -> openRegister());
    }

    private void login() {
        String u = view.txtUser.getText();
        String p = new String(view.txtPass.getPassword());
        try (Connection conn = DatabaseHelper.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM users WHERE username=? AND password=?");
            stmt.setString(1, u); stmt.setString(2, p);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String role = rs.getString("role");
                int uId = rs.getInt("id");
                int mId = -1;
                if ("student".equals(role)) {
                    PreparedStatement m = conn.prepareStatement("SELECT id FROM members WHERE user_id=?");
                    m.setInt(1, uId);
                    ResultSet mr = m.executeQuery();
                    if (mr.next()) mId = mr.getInt("id");
                }
                Session.getInstance().login(uId, mId, role, u);
                view.dispose();
                openDashboard();
            } else { JOptionPane.showMessageDialog(view, "Invalid Login"); }
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void openDashboard() {
        boolean isAdmin = Session.getInstance().isAdmin();
        DashboardView dash = new DashboardView(isAdmin, Session.getInstance().getUsername());
        
        if (!isAdmin) {
            updateStudentStats(dash);
        }
        
        dash.setVisible(true);
        
        // Listeners
        dash.btnLogout.addActionListener(e -> logout(dash));
        dash.btnSideLogout.addActionListener(e -> logout(dash));
        dash.btnSideHome.addActionListener(e -> dash.toFront());

        dash.btnBooks.addActionListener(e -> new BookController(new BookView(isAdmin)));
        dash.btnSideBooks.addActionListener(e -> new BookController(new BookView(isAdmin)));
        dash.btnLeaderboard.addActionListener(e -> new LeaderboardController());

        if (isAdmin) {
            dash.btnMembers.addActionListener(e -> new MemberController(new MemberView()));
            dash.btnReports.addActionListener(e -> new ReportController());
            dash.btnLoanRegistry.addActionListener(e -> new AdminLoanController(new AdminLoanView()));
            dash.btnExtRequests.addActionListener(e -> new ExtensionController(new ExtensionView()));
            dash.btnSideProfile.addActionListener(e -> new MemberController(new MemberView())); 
        } else {
            dash.btnProfile.addActionListener(e -> new ProfileController(new ProfileView()));
            dash.btnMyLoans.addActionListener(e -> new LoanController(new LoanView()));
            dash.btnHistory.addActionListener(e -> new HistoryController());
            dash.btnSideProfile.addActionListener(e -> new ProfileController(new ProfileView()));
        }
    }

    private void updateStudentStats(DashboardView dash) {
        int memberId = Session.getInstance().getMemberId();
        int trustScore = 0;
        
        try (Connection conn = DatabaseHelper.getConnection()) {
            // 1. Get Trust Score
            PreparedStatement stmt = conn.prepareStatement("SELECT trust_score FROM members WHERE id=?");
            stmt.setInt(1, memberId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) trustScore = rs.getInt("trust_score");

            // 2. Calculate Base Limit
            int baseLimit = 2 + (trustScore / 10);
            boolean isTop = false;

            // 3. Check Top 3 Bonus
            String sqlTop = "SELECT member_id FROM (SELECT member_id, COUNT(*) as c FROM loans GROUP BY member_id ORDER BY c DESC LIMIT 3) as top";
            ResultSet rsTop = conn.createStatement().executeQuery(sqlTop);
            while(rsTop.next()) {
                if (rsTop.getInt("member_id") == memberId) {
                    isTop = true;
                    break;
                }
            }

            // 4. Update Dashboard Labels
            dash.lblTrustScore.setText("Trust Score: " + trustScore);
            
            if (isTop) {
                dash.lblBookLimit.setText("Limit: " + baseLimit + " + 5 Bonus");
                dash.lblBookLimit.setForeground(StyleHelper.ACCENT_GREEN);
            } else {
                dash.lblBookLimit.setText("Borrow Limit: " + baseLimit);
                dash.lblBookLimit.setForeground(Color.WHITE);
            }

        } catch (Exception e) { e.printStackTrace(); }
    }

    private void logout(DashboardView dash) {
        Session.getInstance().logout();
        dash.dispose();
        new AuthController(new LoginView()).view.setVisible(true);
    }

    private void openRegister() {
        RegisterView rv = new RegisterView();
        view.setVisible(false);
        rv.setVisible(true);
        rv.btnBack.addActionListener(e -> { rv.dispose(); view.setVisible(true); });
        rv.btnRegister.addActionListener(e -> {
            try (Connection conn = DatabaseHelper.getConnection()) {
                conn.setAutoCommit(false);
                PreparedStatement u = conn.prepareStatement("INSERT INTO users (username, password, role) VALUES (?, ?, 'student')", Statement.RETURN_GENERATED_KEYS);
                u.setString(1, rv.txtUser.getText()); 
                u.setString(2, new String(rv.txtPass.getPassword()));
                u.executeUpdate();
                ResultSet k = u.getGeneratedKeys(); k.next(); int newId = k.getInt(1);
                PreparedStatement m = conn.prepareStatement("INSERT INTO members (user_id, full_name, phone, email) VALUES (?, ?, ?, ?)");
                m.setInt(1, newId); m.setString(2, rv.txtName.getText()); m.setString(3, rv.txtPhone.getText()); m.setString(4, rv.txtEmail.getText());
                m.executeUpdate();
                conn.commit();
                JOptionPane.showMessageDialog(rv, "Account Created! Please Login."); 
                rv.dispose(); view.setVisible(true);
            } catch (Exception ex) { ex.printStackTrace(); JOptionPane.showMessageDialog(rv, "Error: Username may be taken."); }
        });
    }
}