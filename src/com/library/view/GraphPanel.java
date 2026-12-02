package com.library.view;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class GraphPanel extends JPanel {
    private List<String> labels = new ArrayList<>();
    private List<Integer> values = new ArrayList<>();
    private String title;

    public GraphPanel(String title) {
        this.title = title;
        setBackground(StyleHelper.DARK_BG_MAIN);
    }

    public void setData(String[] months, int[] data) {
        labels.clear();
        values.clear();
        for (int i = 0; i < months.length; i++) {
            labels.add(months[i]);
            values.add(data[i]);
        }
        repaint(); // Redraw graph with new data
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (values.isEmpty()) return;

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        int padding = 50;
        int graphHeight = height - (padding * 2);

        // 1. Draw Title
        g2.setColor(Color.WHITE);
        g2.setFont(StyleHelper.CARD_HEADER);
        FontMetrics fmTitle = g2.getFontMetrics();
        g2.drawString(title, (width - fmTitle.stringWidth(title)) / 2, padding / 2);

        // 2. Find Max Value for Scaling
        int max = 0;
        for (int v : values) max = Math.max(max, v);
        if (max == 0) max = 1; // Prevent divide by zero

        // 3. Draw Bars
        int barWidth = (width - (padding * 2)) / values.size();
        g2.setFont(StyleHelper.NORMAL_FONT);
        FontMetrics fm = g2.getFontMetrics();

        for (int i = 0; i < values.size(); i++) {
            int value = values.get(i);
            int barHeight = (int) ((double) value / max * graphHeight);
            
            int x = padding + (i * barWidth) + (barWidth / 4); // Center bar in slot
            int y = height - padding - barHeight;
            int w = barWidth / 2; // Bar thickness

            // Draw Bar
            g2.setColor(StyleHelper.BTN_PRIMARY); // Ocean Blue
            g2.fillRoundRect(x, y, w, barHeight, 10, 10);
            
            // Draw Value (Top of bar)
            g2.setColor(Color.WHITE);
            String valText = String.valueOf(value);
            g2.drawString(valText, x + (w - fm.stringWidth(valText)) / 2, y - 5);

            // Draw Label (Bottom of bar)
            g2.setColor(StyleHelper.TEXT_GREY);
            String label = labels.get(i);
            g2.drawString(label, x + (w - fm.stringWidth(label)) / 2, height - padding + 20);
        }

        // 4. Draw Bottom Line (Axis)
        g2.setColor(Color.GRAY);
        g2.drawLine(padding, height - padding, width - padding, height - padding);
    }
}