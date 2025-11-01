package com.myapp.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;

public class HomePage extends JFrame {

    private final String BRAND_NAME = "SPARK";
    private final int WINDOW_WIDTH = 1000;
    private final int WINDOW_HEIGHT = 700;

    public HomePage() {
        setTitle("SPARK");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setResizable(false);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(createHeaderPanel(BRAND_NAME), BorderLayout.NORTH);

        JPanel centerContainer = new JPanel();
        centerContainer.setLayout(new BoxLayout(centerContainer, BoxLayout.Y_AXIS));
        centerContainer.setBackground(new Color(245, 245, 245));
        centerContainer.setBorder(BorderFactory.createEmptyBorder(20, 50, 50, 50));

        JPanel accentPanel = new JPanel();
        accentPanel.setBackground(Color.BLACK);
        accentPanel.setPreferredSize(new Dimension(WINDOW_WIDTH, 150));
        accentPanel.setLayout(new BorderLayout());
        
        JLabel accentText = new JLabel("<html><div style='text-align: center; padding: 20px;'>"
                + "Welcome to SPARK, where we ignite innovation and style. Our products are crafted with precision "
                + "and designed for the modern lifestyle. Explore our exclusive collection and discover technology "
                + "that inspires. Join the movement and SPARK your life."
                + "</div></html>");
        accentText.setForeground(Color.WHITE);
        accentText.setFont(new Font("Arial", Font.PLAIN, 16));
        accentText.setHorizontalAlignment(SwingConstants.CENTER);
        accentPanel.add(accentText, BorderLayout.CENTER);
        
        centerContainer.add(accentPanel);

        JLabel productsLabel = new JLabel("Our Products");
        productsLabel.setFont(new Font("Arial", Font.BOLD, 22));
        productsLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        productsLabel.setBorder(BorderFactory.createEmptyBorder(30, 0, 15, 0));
        centerContainer.add(productsLabel);

        JPanel imagePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 40, 30));
        imagePanel.setBackground(new Color(245, 245, 245));
        imagePanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel product1Panel = new JPanel();
        product1Panel.setLayout(new BoxLayout(product1Panel, BoxLayout.Y_AXIS));
        product1Panel.setBackground(imagePanel.getBackground());

        JLabel product1 = createProductIcon("l1.jpg", 180, 180);
        product1.setAlignmentX(Component.CENTER_ALIGNMENT);
        product1.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                new ProductPage("SPARK X-Series", "l1.jpg", HomePage.this);
                HomePage.this.dispose();
            }
        });
        product1Panel.add(product1);

        JLabel name1 = new JLabel("SPARK-X-Series");
        name1.setFont(new Font("Arial", Font.BOLD, 16));
        name1.setAlignmentX(Component.CENTER_ALIGNMENT);
        product1Panel.add(name1);

        JLabel price1 = new JLabel("starts from 44,000");
        price1.setFont(new Font("Arial", Font.PLAIN, 14));
        price1.setForeground(Color.DARK_GRAY);
        price1.setAlignmentX(Component.CENTER_ALIGNMENT);
        product1Panel.add(price1);

        imagePanel.add(product1Panel);

        JPanel product2Panel = new JPanel();
        product2Panel.setLayout(new BoxLayout(product2Panel, BoxLayout.Y_AXIS));
        product2Panel.setBackground(imagePanel.getBackground());

        JLabel product2 = createProductIcon("l2.jpg", 180, 180);
        product2.setAlignmentX(Component.CENTER_ALIGNMENT);
        product2.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(HomePage.this, "This product is currently out of stock!");
            }
        });
        product2Panel.add(product2);

        JLabel name2 = new JLabel("SPARK-Z-Series");
        name2.setFont(new Font("Arial", Font.BOLD, 16));
        name2.setAlignmentX(Component.CENTER_ALIGNMENT);
        product2Panel.add(name2);

        JLabel price2 = new JLabel("Out of Stock");
        price2.setFont(new Font("Arial", Font.BOLD, 16));
        price2.setForeground(Color.RED);
        price2.setAlignmentX(Component.CENTER_ALIGNMENT);
        product2Panel.add(price2);

        imagePanel.add(product2Panel);

        centerContainer.add(imagePanel);
        add(centerContainer, BorderLayout.CENTER);

        add(createFooterPanel("Official website of SPARK"), BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel createHeaderPanel(String titleText) {
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(Color.BLACK);
        headerPanel.setPreferredSize(new Dimension(getWidth(), 70));
        headerPanel.setLayout(new GridBagLayout());

        JLabel headerTitle = new JLabel(titleText);
        headerTitle.setForeground(Color.WHITE);
        headerTitle.setFont(new Font("ROG Fonts", Font.BOLD, 32));
        headerPanel.add(headerTitle);
        return headerPanel;
    }

    private JPanel createFooterPanel(String text) {
        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(Color.BLACK);
        footerPanel.setPreferredSize(new Dimension(getWidth(), 40));
        footerPanel.setLayout(new GridBagLayout());

        JLabel footerLabel = new JLabel(text);
        footerLabel.setForeground(Color.GRAY);
        footerLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        footerPanel.add(footerLabel);
        return footerPanel;
    }

    private JLabel createProductIcon(String imageName, int w, int h) {
        ImageIcon icon = loadScaledIcon(imageName, w, h);
        JLabel imageLabel = new JLabel(icon);
        imageLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return imageLabel;
    }

    private ImageIcon loadScaledIcon(String imageName, int w, int h) {
        URL url = getClass().getResource("/resources/images/" + imageName);
        if (url == null) {
            String alt = null;
            if (imageName.endsWith(".jpg")) {
                alt = imageName.substring(0, imageName.length() - 4) + ".jpeg";
            } else if (imageName.endsWith(".jpeg")) {
                alt = imageName.substring(0, imageName.length() - 5) + ".jpg";
            } else {
                alt = imageName + ".jpg";
                if (getClass().getResource("/resources/images/" + alt) == null) {
                    alt = imageName + ".jpeg";
                }
            }
            url = getClass().getResource("/resources/images/" + alt);
            if (url == null) {
                return placeholderIcon(w, h, "No Image");
            }
        }
        ImageIcon icon = new ImageIcon(url);
        Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }

    private ImageIcon placeholderIcon(int w, int h, String text) {
        Image img = new java.awt.image.BufferedImage(w, h, java.awt.image.BufferedImage.TYPE_INT_RGB);
        Graphics2D g2 = (Graphics2D) img.getGraphics();
        g2.setColor(new Color(230, 230, 230));
        g2.fillRect(0, 0, w, h);
        g2.setColor(Color.DARK_GRAY);
        g2.drawRect(0, 0, w - 1, h - 1);
        g2.setFont(new Font("Arial", Font.PLAIN, 14));
        FontMetrics fm = g2.getFontMetrics();
        int x = (w - fm.stringWidth(text)) / 2;
        int y = (h - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(text, x, y);
        g2.dispose();
        return new ImageIcon(img);
    }
}
