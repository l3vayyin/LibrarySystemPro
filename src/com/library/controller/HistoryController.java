package com.library.controller;
import com.library.core.*;
import com.library.view.HistoryView;
import java.sql.*;
import java.util.Vector;

public class HistoryController {
    public HistoryController() {
        HistoryView view = new HistoryView();
        try (Connection c = DatabaseHelper.getConnection()) {
            PreparedStatement s = c.prepareStatement("SELECT b.title, l.issue_date, l.return_date, l.status FROM loans l JOIN books b ON l.book_id=b.id WHERE l.member_id=?");
            s.setInt(1, Session.getInstance().getMemberId());
            ResultSet rs = s.executeQuery();
            while(rs.next()) {
                Vector<String> r = new Vector<>();
                r.add(rs.getString(1)); r.add(rs.getString(2)); r.add(rs.getString(3)); r.add(rs.getString(4));
                view.model.addRow(r);
            }
        } catch(Exception e){}
        view.setVisible(true);
    }
}