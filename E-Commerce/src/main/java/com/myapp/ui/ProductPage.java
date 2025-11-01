package com.myapp.ui;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class ProductPage extends JFrame {

    private JLabel imageLabel;
    private int currentImageIndex = 0;
    private String[] imagePaths = {"i1.jpeg", "i2.jpeg", "i3.jpeg"};
    private final String PRODUCT_NAME;

    public ProductPage(String productName, String initialImagePath, JFrame prev) {
        this.PRODUCT_NAME = productName;

        setTitle(PRODUCT_NAME + " Details");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setResizable(false);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(createHeaderPanel("SPARK"), BorderLayout.NORTH);

        JPanel centerContainer = new JPanel(new BorderLayout(20, 20));
        centerContainer.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JPanel carouselPanel = createCarouselPanel();
        centerContainer.add(carouselPanel, BorderLayout.NORTH);

        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new BoxLayout(detailsPanel, BoxLayout.Y_AXIS));
        detailsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

    JLabel nameLabel = new JLabel(PRODUCT_NAME);
    nameLabel.setFont(new Font("Arial", Font.BOLD, 30));
    nameLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
    nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT); 
    detailsPanel.add(nameLabel);

    JLabel priceLabel = new JLabel("Base Price: Rs. 44,000");
    priceLabel.setFont(new Font("Arial", Font.BOLD, 18));
    priceLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
    priceLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
    detailsPanel.add(priceLabel);

    JTextArea descArea = new JTextArea(
        "The SPARK X-Series is engineered for peak performance and portability. " +
            "Featuring a lightweight aluminum chassis, an edge-to-edge display, and " +
            "all-day battery life. Customizable for creative professionals and hardcore gamers.");
        descArea.setFont(new Font("Arial", Font.PLAIN, 16));
        descArea.setEditable(false);
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        descArea.setBackground(getBackground());
        descArea.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));
    descArea.setAlignmentX(Component.LEFT_ALIGNMENT);
        detailsPanel.add(descArea);

        centerContainer.add(detailsPanel, BorderLayout.CENTER);

        add(centerContainer, BorderLayout.CENTER);

        JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 24, 10));

        JButton backBottom = new JButton("Back");
        backBottom.setFont(new Font("Arial", Font.BOLD, 14));
        backBottom.setBackground(Color.BLACK);
        backBottom.setForeground(Color.WHITE);
        backBottom.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        backBottom.setFocusPainted(false);
        backBottom.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        backBottom.addActionListener(e -> { new HomePage(); dispose(); });
        actionsPanel.add(backBottom);

        JButton customizeBottom = new JButton("Customize & Buy Now");
        customizeBottom.setFont(new Font("Arial", Font.BOLD, 14));
        customizeBottom.setBackground(Color.BLACK);
        customizeBottom.setForeground(Color.WHITE);
        customizeBottom.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        customizeBottom.setFocusPainted(false);
        customizeBottom.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        customizeBottom.addActionListener(e -> {
            new DescriptionPage(PRODUCT_NAME, descArea.getText(), ProductPage.this);
            ProductPage.this.dispose();
        });
        actionsPanel.add(customizeBottom);

        JPanel southContainer = new JPanel(new BorderLayout());
        southContainer.add(actionsPanel, BorderLayout.CENTER);
        southContainer.add(createFooterPanel("Official website of SPARK"), BorderLayout.SOUTH);

        add(southContainer, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel createCarouselPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 0));

        imageLabel = new JLabel(loadScaledIcon(imagePaths[currentImageIndex], 400, 250));
        panel.add(imageLabel, BorderLayout.CENTER);

        JButton prevButton = new JButton("<");
        JButton nextButton = new JButton(">");

        Font arrowFont = new Font("Arial", Font.BOLD, 24);
        Dimension buttonSize = new Dimension(50, 50);

        prevButton.setFont(arrowFont);
        prevButton.setPreferredSize(buttonSize);
        prevButton.setFocusPainted(false);
        prevButton.setBorder(BorderFactory.createEmptyBorder());
        prevButton.setContentAreaFilled(false);
        prevButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        nextButton.setFont(arrowFont);
        nextButton.setPreferredSize(buttonSize);
        nextButton.setFocusPainted(false);
        nextButton.setBorder(BorderFactory.createEmptyBorder());
        nextButton.setContentAreaFilled(false);
        nextButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        prevButton.addActionListener(e -> changeImage(-1));
        nextButton.addActionListener(e -> changeImage(1));

        panel.add(prevButton, BorderLayout.WEST);
        panel.add(nextButton, BorderLayout.EAST);

        return panel;
    }

    private void changeImage(int direction) {
        currentImageIndex = (currentImageIndex + direction + imagePaths.length) % imagePaths.length;
        imageLabel.setIcon(loadScaledIcon(imagePaths[currentImageIndex], 400, 250));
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
