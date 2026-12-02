package com.library.controller;

import com.library.core.*;
import com.library.view.ProfileView;
import javax.swing.*;
import java.awt.CardLayout;
import java.sql.*;

public class ProfileController {
    private ProfileView view;
    private int memberId;

    public ProfileController(ProfileView view) {
        this.view = view;
        this.memberId = Session.getInstance().getMemberId();
        this.view.setVisible(true);
        
        loadProfile();
        loadRank(); 

        view.btnEdit.addActionListener(e -> showScreen("EDIT"));
        view.btnCancel.addActionListener(e -> showScreen("DISPLAY"));
        view.btnBack.addActionListener(e -> view.dispose());
        view.btnSave.addActionListener(e -> saveProfile());
    }

    private void showScreen(String name) {
        CardLayout cl = (CardLayout) ((JPanel) view.getContentPane().getComponent(1)).getLayout();
        cl.show((JPanel) view.getContentPane().getComponent(1), name);
    }

    private void loadProfile() {
        try (Connection conn = DatabaseHelper.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM members WHERE id=?");
            stmt.setInt(1, memberId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String name = rs.getString("full_name");
                String phone = rs.getString("phone");
                String email = rs.getString("email");
                int trust = rs.getInt("trust_score");

                // --- 1. SET BASIC INFO ---
                view.lblNameVal.setText(name);
                view.lblPhoneVal.setText(phone);
                view.lblEmailVal.setText(email);
                
                view.txtName.setText(name);
                view.txtPhone.setText(phone);
                view.txtEmail.setText(email);

                // --- 2. SET STATS ---
                view.lblTrustVal.setText(String.valueOf(trust));
                
                // CALCULATE LIMIT
                int limit = 2 + (trust / 10);
                if (isTopStudent(conn)) limit += 5;
                
                view.lblLimitVal.setText(String.valueOf(limit));
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
    
    private void loadRank() {
        try (Connection conn = DatabaseHelper.getConnection()) {
            String sql = "SELECT COUNT(*) FROM (SELECT member_id, COUNT(*) as c FROM loans GROUP BY member_id HAVING c > (SELECT COUNT(*) FROM loans WHERE member_id=?)) as better_players";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, memberId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int rank = rs.getInt(1) + 1; 
                view.lblRankVal.setText("Current Rank: #" + rank);
            }
        } catch (Exception e) { view.lblRankVal.setText("Rank: Unranked"); }
    }

    private boolean isTopStudent(Connection conn) {
        try {
            String sql = "SELECT member_id FROM (SELECT member_id, COUNT(*) as c FROM loans GROUP BY member_id ORDER BY c DESC LIMIT 3) as top";
            ResultSet rs = conn.createStatement().executeQuery(sql);
            while(rs.next()) {
                if (rs.getInt("member_id") == memberId) return true;
            }
        } catch (Exception e) {}
        return false;
    }

    private void saveProfile() {
        try (Connection conn = DatabaseHelper.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement("UPDATE members SET full_name=?, phone=?, email=? WHERE id=?");
            stmt.setString(1, view.txtName.getText());
            stmt.setString(2, view.txtPhone.getText());
            stmt.setString(3, view.txtEmail.getText());
            stmt.setInt(4, memberId);
            stmt.executeUpdate();

            String newPass = new String(view.txtPass.getPassword());
            if (!newPass.isEmpty()) {
                PreparedStatement p = conn.prepareStatement("UPDATE users SET password=? WHERE id=?");
                p.setString(1, newPass);
                p.setInt(2, Session.getInstance().getUserId());
                p.executeUpdate();
            }

            JOptionPane.showMessageDialog(view, "Profile Updated!");
            loadProfile();
            showScreen("DISPLAY");
        } catch (Exception e) { e.printStackTrace(); }
    }
}