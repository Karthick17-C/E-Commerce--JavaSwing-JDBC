package com.myapp.ui;

import javax.swing.*;
import java.awt.*;

public class DescriptionPage extends JFrame {

    private final String PRODUCT_NAME;
    private final String PRODUCT_DESC;
    private JFrame previousFrame;

    public DescriptionPage(String productName, String productDesc, JFrame prev) {
        this.PRODUCT_NAME = productName;
        this.PRODUCT_DESC = productDesc;
        this.previousFrame = prev;

        setTitle("Product Description");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setResizable(false);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(createHeaderPanel("SPARK"), BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JLabel titleLabel = new JLabel("Description");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 30));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(titleLabel);

        centerPanel.add(Box.createRigidArea(new Dimension(0, 20)));

    JTextArea descriptionArea = new JTextArea(
        "Colors: Available in Silver, Black, and Blue.\n\n" +
        "Processors: X-Series (8-core, 10-core, or 12-core) for scalable performance.\n\n" +
        "Memory (RAM): 8GB, 12GB, or 16GB DDR4 for smooth multitasking.\n\n" +
        "Storage: Fast SSD options — 256GB, 512GB, or 1TB.\n\n" +
        "Display: Choose 13.3 inch, 15.6 inch, or 16 inch panels.\n\n" +
        "Graphics: Integrated graphics, or dedicated NVIDIA GeForce RTX 2050 / RTX 3050.\n\n" +
        "Webcam: 480p, 720p, or 1080p.\n\n" +
        "Productivity: Microsoft Office options — None, Home, or Professional.\n\n" +
        "Note: Final price depends on the configuration you choose during customization."
    );
        descriptionArea.setFont(new Font("Arial", Font.PLAIN, 16));
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setLineWrap(true);
        descriptionArea.setEditable(false);
        descriptionArea.setBackground(getBackground());
        descriptionArea.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(descriptionArea);

        centerPanel.add(Box.createVerticalGlue());

        add(centerPanel, BorderLayout.CENTER);

        JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 24, 10));

        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setBackground(Color.BLACK);
        backButton.setForeground(Color.WHITE);
        backButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        backButton.setFocusPainted(false);
        backButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        backButton.addActionListener(e -> {
            if (previousFrame != null) previousFrame.setVisible(true);
            dispose();
        });
        actionsPanel.add(backButton);

        JButton continueButton = new JButton("Continue to Customization");
        continueButton.setFont(new Font("Arial", Font.BOLD, 14));
        continueButton.setBackground(Color.BLACK);
        continueButton.setForeground(Color.WHITE);
        continueButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        continueButton.setFocusPainted(false);
        continueButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        continueButton.addActionListener(e -> {
            new CustomizationPage(PRODUCT_NAME, PRODUCT_DESC, this);
            dispose();
        });
        actionsPanel.add(continueButton);

        JPanel southContainer = new JPanel(new BorderLayout());
        southContainer.add(actionsPanel, BorderLayout.CENTER);
        southContainer.add(createFooterPanel("Official website of SPARK"), BorderLayout.SOUTH);

        add(southContainer, BorderLayout.SOUTH);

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
}
