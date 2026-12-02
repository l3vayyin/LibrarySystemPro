package com.library.view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.imageio.ImageIO;

public class ReportView extends JFrame {
    public JTabbedPane tabPane = new JTabbedPane();
    
    // Stats Labels
    public JLabel lblBooks = createStatLabel();
    public JLabel lblMembers = createStatLabel();
    public JLabel lblActive = createStatLabel();
    public JLabel lblOverdue = createStatLabel();
    
    public GraphPanel graph = new GraphPanel("Monthly Borrowing Trends");

    // Tables
    public JTable table;
    public DefaultTableModel model;
    
    public JTable tblTopBooks;
    public DefaultTableModel modelTopBooks;
    public JTable tblTopStudents;
    public DefaultTableModel modelTopStudents;

    // Buttons
    public JButton btnExport = new JButton("Generate Report");
    public JButton btnRefresh = new JButton("Refresh Data");

    // Filters
    public JComboBox<String> cmbYear = new JComboBox<>(new String[]{"All Years", "2025", "2026", "2027"});
    public JComboBox<String> cmbMonth = new JComboBox<>(new String[]{"All Months", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"});

    public ReportView() {
        setTitle("Library Analytics");
        setSize(1100, 750);
        setLocationRelativeTo(null);
        getContentPane().setBackground(StyleHelper.DARK_BG_MAIN);
        setLayout(new BorderLayout());

        StyleHelper.styleCustomTabs(tabPane); 

        // --- TAB 1: OVERVIEW ---
        JPanel overviewPanel = new JPanel(new BorderLayout());
        overviewPanel.setBackground(StyleHelper.DARK_BG_MAIN);
        
        JPanel cardsPanel = new JPanel(new GridLayout(1, 4, 15, 0));
        cardsPanel.setBackground(StyleHelper.DARK_BG_MAIN);
        cardsPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        cardsPanel.setPreferredSize(new Dimension(getWidth(), 180));
        
        cardsPanel.add(createCard("Total Books", lblBooks, new Color(65, 88, 208)));
        cardsPanel.add(createCard("Total Members", lblMembers, new Color(43, 193, 85)));
        cardsPanel.add(createCard("Active Loans", lblActive, new Color(255, 159, 67)));
        cardsPanel.add(createCard("Overdue", lblOverdue, new Color(231, 76, 60)));
        
        graph.setBorder(new EmptyBorder(10, 20, 20, 20));

        overviewPanel.add(cardsPanel, BorderLayout.NORTH);
        overviewPanel.add(graph, BorderLayout.CENTER);

        // --- TAB 2: LOGS ---
        JPanel detailPanel = new JPanel(new BorderLayout());
        detailPanel.setBackground(StyleHelper.DARK_BG_MAIN);
        
        JPanel filterPanel = new JPanel();
        filterPanel.setBackground(StyleHelper.DARK_BG_MAIN);
        filterPanel.setBorder(new EmptyBorder(10, 0, 10, 0));
        
        JLabel l1 = new JLabel("Filter:"); l1.setForeground(Color.WHITE);
        filterPanel.add(l1); 
        StyleHelper.styleComboBox(cmbYear);
        StyleHelper.styleComboBox(cmbMonth);
        filterPanel.add(cmbYear); filterPanel.add(cmbMonth); 
        StyleHelper.styleButton(btnRefresh, StyleHelper.BTN_NEUTRAL);
        filterPanel.add(btnRefresh);
        
        String[] cols = {"ID", "Name", "Title", "Issue", "Return", "Status"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        StyleHelper.styleTable(table);
        table.removeColumn(table.getColumnModel().getColumn(0));
        
        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(StyleHelper.DARK_BG_MAIN);
        scroll.setBackground(StyleHelper.DARK_BG_MAIN);
        scroll.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 30));
        
        JPanel btnPanel = new JPanel(); 
        btnPanel.setBackground(StyleHelper.DARK_BG_MAIN);
        btnPanel.setBorder(new EmptyBorder(10, 0, 10, 0));
        StyleHelper.styleButton(btnExport, StyleHelper.BTN_PRIMARY);
        btnPanel.add(btnExport);
        
        detailPanel.add(filterPanel, BorderLayout.NORTH);
        detailPanel.add(scroll, BorderLayout.CENTER);
        detailPanel.add(btnPanel, BorderLayout.SOUTH);

        // --- TAB 3: LEADERBOARDS ---
        JPanel rankingPanel = new JPanel(new GridLayout(1, 2, 30, 0));
        rankingPanel.setBackground(StyleHelper.DARK_BG_MAIN);
        rankingPanel.setBorder(new EmptyBorder(30, 30, 30, 30));

        JPanel pnlBooks = new JPanel(new BorderLayout());
        pnlBooks.setBackground(StyleHelper.DARK_BG_MAIN);
        JLabel lblTopBooks = new JLabel("🔥 Most Borrowed Books", SwingConstants.CENTER);
        lblTopBooks.setFont(StyleHelper.CARD_HEADER);
        lblTopBooks.setForeground(StyleHelper.ACCENT_PURPLE);
        lblTopBooks.setBorder(new EmptyBorder(0,0,15,0));
        
        modelTopBooks = new DefaultTableModel(new String[]{"Book Title", "Times Borrowed"}, 0);
        tblTopBooks = new JTable(modelTopBooks);
        StyleHelper.styleTable(tblTopBooks);
        pnlBooks.add(lblTopBooks, BorderLayout.NORTH);
        JScrollPane sc1 = new JScrollPane(tblTopBooks);
        sc1.getViewport().setBackground(StyleHelper.DARK_BG_MAIN);
        sc1.setBackground(StyleHelper.DARK_BG_MAIN);
        sc1.setBorder(BorderFactory.createEmptyBorder());
        pnlBooks.add(sc1, BorderLayout.CENTER);

        JPanel pnlStudents = new JPanel(new BorderLayout());
        pnlStudents.setBackground(StyleHelper.DARK_BG_MAIN);
        JLabel lblTopStuds = new JLabel("🏆 Top Active Students", SwingConstants.CENTER);
        lblTopStuds.setFont(StyleHelper.CARD_HEADER);
        lblTopStuds.setForeground(StyleHelper.BTN_SUCCESS);
        lblTopStuds.setBorder(new EmptyBorder(0,0,15,0));
        
        modelTopStudents = new DefaultTableModel(new String[]{"Student Name", "Books Read"}, 0);
        tblTopStudents = new JTable(modelTopStudents);
        StyleHelper.styleTable(tblTopStudents);
        pnlStudents.add(lblTopStuds, BorderLayout.NORTH);
        JScrollPane sc2 = new JScrollPane(tblTopStudents);
        sc2.getViewport().setBackground(StyleHelper.DARK_BG_MAIN);
        sc2.setBackground(StyleHelper.DARK_BG_MAIN);
        sc2.setBorder(BorderFactory.createEmptyBorder());
        pnlStudents.add(sc2, BorderLayout.CENTER);

        rankingPanel.add(pnlBooks);
        rankingPanel.add(pnlStudents);

        tabPane.addTab("Dashboard Stats", overviewPanel);
        tabPane.addTab("Transaction Log", detailPanel);
        tabPane.addTab("Leaderboards", rankingPanel);
        
        add(tabPane, BorderLayout.CENTER);
    }
    
    public void updateGraph(int[] monthlyData) {
        graph.setData(new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"}, monthlyData);
    }

    // --- CRASH PROOF REPORT GENERATOR ---
    public void printPDF() {
        try {
            // 1. CAPTURE GRAPH AS IMAGE (WITH SAFETY CHECK)
            int w = graph.getWidth();
            int h = graph.getHeight();
            
            // FIX: If width is 0 (because tab is hidden), force a valid size
            if (w <= 0 || h <= 0) {
                w = 600;
                h = 300;
                graph.setSize(w, h);
            }
            
            BufferedImage image = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
            Graphics2D g2 = image.createGraphics();
            graph.paint(g2); 
            g2.dispose();
            
            File tempImg = new File("chart_temp.png");
            ImageIO.write(image, "png", tempImg);
            String imgPath = tempImg.toURI().toURL().toString();

            // 2. BUILD HTML REPORT
            String date = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());
            
            StringBuilder html = new StringBuilder();
            html.append("<html><head><style>");
            html.append("body { font-family: sans-serif; color: #333; }");
            html.append("h1 { text-align: center; margin-bottom: 5px; }");
            html.append("h3 { text-align: center; color: #666; font-weight: normal; }");
            html.append("table { width: 100%; border-collapse: collapse; margin-top: 15px; font-size: 10px; }");
            html.append("th { background-color: #333; color: white; padding: 6px; }");
            html.append("td { border: 1px solid #ccc; padding: 5px; }");
            html.append("</style></head><body>");

            html.append("<h1>Library Analytics Report</h1>");
            html.append("<h3>Generated on: " + date + "</h3><hr>");

            html.append("<table style='border:none; margin-bottom: 20px;'><tr>");
            html.append("<td style='background:#e8f4fd; border:none; padding:15px;'><b>Books:</b> " + lblBooks.getText() + "</td>");
            html.append("<td style='background:#e9f7ef; border:none; padding:15px;'><b>Members:</b> " + lblMembers.getText() + "</td>");
            html.append("<td style='background:#fef5e7; border:none; padding:15px;'><b>Active Loans:</b> " + lblActive.getText() + "</td>");
            html.append("<td style='background:#fdedec; border:none; padding:15px;'><b>Overdue:</b> " + lblOverdue.getText() + "</td>");
            html.append("</tr></table>");

            // Embed Graph
            html.append("<h2 style='text-align:center;'>Monthly Trends</h2>");
            html.append("<div style='text-align:center;'><img src='" + imgPath + "' width='500' height='300'></div><br>");

            // Table Data
            html.append("<h2>Transaction Log</h2>");
            html.append("<table><tr><th>Student</th><th>Book Title</th><th>Issue Date</th><th>Return Date</th><th>Status</th></tr>");

            for (int i = 0; i < table.getRowCount(); i++) {
                html.append("<tr>");
                html.append("<td>" + model.getValueAt(i, 1) + "</td>");
                html.append("<td>" + model.getValueAt(i, 2) + "</td>");
                html.append("<td>" + model.getValueAt(i, 3) + "</td>");
                Object ret = model.getValueAt(i, 4);
                html.append("<td>" + (ret == null ? "-" : ret) + "</td>");
                html.append("<td>" + model.getValueAt(i, 5) + "</td>");
                html.append("</tr>");
            }
            html.append("</table></body></html>");

            JTextPane printer = new JTextPane();
            printer.setContentType("text/html");
            printer.setText(html.toString());
            printer.print(new MessageFormat("Library Report"), new MessageFormat("Page {0}"));

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error generating report: " + e.getMessage());
        }
    }

    private JPanel createCard(String title, JLabel val, Color c) {
        StyleHelper.RoundedPanel p = new StyleHelper.RoundedPanel(c);
        p.setLayout(new BorderLayout());
        p.setBorder(new EmptyBorder(15, 15, 15, 15));
        JLabel t = new JLabel(title, SwingConstants.CENTER); 
        t.setFont(StyleHelper.CARD_TITLE_FONT);
        t.setForeground(Color.WHITE);
        val.setForeground(Color.WHITE); 
        p.add(t, BorderLayout.NORTH);
        p.add(val, BorderLayout.CENTER);
        return p;
    }
    private static JLabel createStatLabel() {
        JLabel l = new JLabel("...", SwingConstants.CENTER); 
        l.setFont(new Font("SansSerif", Font.BOLD, 42)); 
        return l;
    }
}