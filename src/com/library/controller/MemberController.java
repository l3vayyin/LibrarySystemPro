package com.library.controller;

import com.library.core.DatabaseHelper;
import com.library.view.MemberView;
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.Vector;

public class MemberController {
    private MemberView view;

    public MemberController(MemberView view) {
        this.view = view;
        loadMembers();
        view.setVisible(true);

        view.btnRefresh.addActionListener(e -> loadMembers());
        view.btnEdit.addActionListener(e -> editMember());
        view.btnDelete.addActionListener(e -> deleteMember());
    }

    private void loadMembers() {
        try (Connection conn = DatabaseHelper.getConnection()) {
            ResultSet rs = conn.createStatement().executeQuery(
                "SELECT u.id, m.full_name, m.phone, m.email, m.trust_score " +
                "FROM members m JOIN users u ON m.user_id = u.id"
            );
            view.model.setRowCount(0);
            while(rs.next()) {
                Vector<String> r = new Vector<>();
                r.add(String.valueOf(rs.getInt("id"))); 
                r.add(rs.getString("full_name"));
                r.add(rs.getString("phone"));
                r.add(rs.getString("email"));
                r.add(String.valueOf(rs.getInt("trust_score")));
                view.model.addRow(r);
            }
        } catch(Exception e) { e.printStackTrace(); }
    }

    private void editMember() {
        int r = view.table.getSelectedRow();
        if(r == -1) { JOptionPane.showMessageDialog(view, "Select a student first."); return; }
        
        String userId = (String) view.model.getValueAt(r, 0);
        
        // 1. Fetch current details including Username
        String currentName = "", currentPhone = "", currentEmail = "", currentUsername = "";
        try (Connection conn = DatabaseHelper.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(
                "SELECT m.full_name, m.phone, m.email, u.username " +
                "FROM members m JOIN users u ON m.user_id = u.id WHERE u.id=?"
            );
            stmt.setString(1, userId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                currentName = rs.getString("full_name");
                currentPhone = rs.getString("phone");
                currentEmail = rs.getString("email");
                currentUsername = rs.getString("username");
            }
        } catch (Exception e) { e.printStackTrace(); return; }

        // 2. Create a Custom Panel with 5 Fields
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        JTextField txtName = new JTextField(currentName);
        JTextField txtPhone = new JTextField(currentPhone);
        JTextField txtEmail = new JTextField(currentEmail);
        JTextField txtUser = new JTextField(currentUsername);
        JPasswordField txtPass = new JPasswordField(); // Blank by default

        panel.add(new JLabel("Full Name:")); panel.add(txtName);
        panel.add(new JLabel("Phone:")); panel.add(txtPhone);
        panel.add(new JLabel("Email:")); panel.add(txtEmail);
        panel.add(new JLabel("Username:")); panel.add(txtUser);
        panel.add(new JLabel("New Password (Leave empty to keep):")); panel.add(txtPass);

        int result = JOptionPane.showConfirmDialog(view, panel, "Edit Student Details", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            try (Connection conn = DatabaseHelper.getConnection()) {
                conn.setAutoCommit(false);

                // Update Profile
                PreparedStatement p1 = conn.prepareStatement("UPDATE members SET full_name=?, phone=?, email=? WHERE user_id=?");
                p1.setString(1, txtName.getText()); 
                p1.setString(2, txtPhone.getText()); 
                p1.setString(3, txtEmail.getText()); 
                p1.setString(4, userId);
                p1.executeUpdate();

                // Update Username
                PreparedStatement p2 = conn.prepareStatement("UPDATE users SET username=? WHERE id=?");
                p2.setString(1, txtUser.getText());
                p2.setString(2, userId);
                p2.executeUpdate();

                // Update Password ONLY if typed
                String newPass = new String(txtPass.getPassword());
                if (!newPass.trim().isEmpty()) {
                    PreparedStatement p3 = conn.prepareStatement("UPDATE users SET password=? WHERE id=?");
                    p3.setString(1, newPass);
                    p3.setString(2, userId);
                    p3.executeUpdate();
                }

                conn.commit();
                JOptionPane.showMessageDialog(view, "Student Updated Successfully!");
                loadMembers();
            } catch (Exception e) { e.printStackTrace(); JOptionPane.showMessageDialog(view, "Error: Username might be taken."); }
        }
    }

    private void deleteMember() {
        int r = view.table.getSelectedRow();
        if(r == -1) { JOptionPane.showMessageDialog(view, "Select a student."); return; }
        
        String uid = (String)view.model.getValueAt(r, 0);
        try (Connection conn = DatabaseHelper.getConnection()) {
            PreparedStatement chk = conn.prepareStatement("SELECT count(*) FROM loans WHERE member_id=(SELECT id FROM members WHERE user_id=?) AND status='Borrowed'");
            chk.setString(1, uid);
            ResultSet rs = chk.executeQuery();
            if(rs.next() && rs.getInt(1) > 0) { JOptionPane.showMessageDialog(view, "Cannot delete: Student has borrowed books!"); return; }

            if(JOptionPane.showConfirmDialog(view, "Delete this user?") == JOptionPane.YES_OPTION) {
                conn.createStatement().executeUpdate("DELETE FROM users WHERE id=" + uid);
                loadMembers();
            }
        } catch(Exception e) { e.printStackTrace(); }
    }
}