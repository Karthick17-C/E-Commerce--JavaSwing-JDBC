package com.myapp.ui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

public class CustomizationPage extends JFrame {

    private JLabel priceLabel;
    private JComboBox<String> colorBox, processorBox, ramBox, ssdBox, displayBox, gpuBox, webcamBox, officeBox;
    private Map<String, Integer> prices = new HashMap<>();
    private final int BASE_PRICE = 30000;
    private final String PRODUCT_NAME;
    private JFrame previousFrame;

    public CustomizationPage(String productName, String productDesc, JFrame prev) {
        this.PRODUCT_NAME = productName;
        this.previousFrame = prev;

        setTitle("Customize " + PRODUCT_NAME);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setResizable(false);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(createHeaderPanel("SPARK"), BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(9, 2, 15, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        String[] colors = {"Silver", "Black", "Blue"};
    String[] processors = {"X-Series (8-core)", "X-Series (10-core)", "X-Series (12-core)"};
        String[] rams = {"8GB", "12GB", "16GB"};
        String[] ssds = {"256GB", "512GB", "1TB"};
    String[] displays = {"13.3 inch", "15.6 inch", "16 inch"};
    String[] gpus = {"Integrated", "RTX 2050", "RTX 3050"};
    String[] webcams = {"480p", "720p", "1080p"};
        String[] offices = {"None", "MS Office Home", "MS Office Professional"};

        colorBox = createField(centerPanel, "Color", colors);
        processorBox = createField(centerPanel, "Processor", processors);
        ramBox = createField(centerPanel, "RAM", rams);
        ssdBox = createField(centerPanel, "SSD", ssds);
        displayBox = createField(centerPanel, "Display", displays);
        gpuBox = createField(centerPanel, "GPU", gpus);
        webcamBox = createField(centerPanel, "Webcam", webcams);
        officeBox = createField(centerPanel, "MS Office", offices);

        priceLabel = new JLabel("Total Price: Rs.", SwingConstants.CENTER);
        priceLabel.setFont(new Font("Arial", Font.BOLD, 24));
        priceLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

    JButton confirmButton = new JButton("Review & Confirm");
        confirmButton.setFont(new Font("Arial", Font.BOLD, 18));
        confirmButton.setBackground(new Color(0, 150, 255));
        confirmButton.setForeground(Color.WHITE);
        confirmButton.addActionListener(e -> {
            new OrderConfirmationPage(PRODUCT_NAME, getCustomizationDetails(), updatePrice(), CustomizationPage.this);
            CustomizationPage.this.dispose();
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 24, 10));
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
        buttonPanel.add(backButton);
        
        confirmButton.setFont(new Font("Arial", Font.BOLD, 14));
        confirmButton.setBackground(Color.BLACK);
        confirmButton.setForeground(Color.WHITE);
        confirmButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        confirmButton.setFocusPainted(false);
        confirmButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        buttonPanel.add(confirmButton);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 0, 50));
        bottomPanel.add(priceLabel, BorderLayout.NORTH);
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);

        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(bottomPanel, BorderLayout.CENTER);
        southPanel.add(createFooterPanel("Official website of SPARK"), BorderLayout.SOUTH);

        add(centerPanel, BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);

        initializePrices();
        ActionListener updateListener = e -> updatePrice();
        colorBox.addActionListener(updateListener);
        processorBox.addActionListener(updateListener);
        ramBox.addActionListener(updateListener);
        ssdBox.addActionListener(updateListener);
        displayBox.addActionListener(updateListener);
        gpuBox.addActionListener(updateListener);
        webcamBox.addActionListener(updateListener);
        officeBox.addActionListener(updateListener);

        updatePrice();
        setVisible(true);
    }

    private JComboBox<String> createField(JPanel panel, String label, String[] options) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Arial", Font.PLAIN, 18));
        JComboBox<String> box = new JComboBox<>(options);
        box.setFont(new Font("Arial", Font.PLAIN, 16));
        panel.add(lbl);
        panel.add(box);
        return box;
    }

    private void initializePrices() {
        prices.put("Silver", 1000); prices.put("Black", 1000); prices.put("Blue", 1000);
        prices.put("X-Series (8-core)", 5000); prices.put("X-Series (10-core)", 7000); prices.put("X-Series (12-core)", 8000);
        prices.put("8GB", 1000); prices.put("12GB", 3000); prices.put("16GB", 6000);
        prices.put("256GB", 2000); prices.put("512GB", 4000); prices.put("1TB", 6000);
        prices.put("13.3 inch", 1000); prices.put("15.6 inch", 2000); prices.put("16 inch", 4000);
        prices.put("Integrated", 2000); prices.put("RTX 2050", 6000); prices.put("RTX 3050", 9000);
        prices.put("480p", 2000); prices.put("720p", 4000); prices.put("1080p", 8000);
        prices.put("None", 0); prices.put("MS Office Home", 4000); prices.put("MS Office Professional", 6000);
    }

    private int updatePrice() {
        int total = BASE_PRICE;
        total += prices.get((String) colorBox.getSelectedItem());
        total += prices.get((String) processorBox.getSelectedItem());
        total += prices.get((String) ramBox.getSelectedItem());
        total += prices.get((String) ssdBox.getSelectedItem());
        total += prices.get((String) displayBox.getSelectedItem());
        total += prices.get((String) gpuBox.getSelectedItem());
        total += prices.get((String) webcamBox.getSelectedItem());
        total += prices.get((String) officeBox.getSelectedItem());
        priceLabel.setText(String.format("Total Price: Rs. %,d", total));
        return total;
    }

    private String getCustomizationDetails() {
        return String.format(
                "Product: %s\n" +
                        "Color: %s\n" +
                        "Processor: %s\n" +
                        "RAM: %s\n" +
                        "SSD: %s\n" +
                        "Display: %s\n" +
                        "GPU: %s\n" +
                        "Webcam: %s\n" +
                        "Office: %s",
                PRODUCT_NAME,
                colorBox.getSelectedItem(),
                processorBox.getSelectedItem(),
                ramBox.getSelectedItem(),
                ssdBox.getSelectedItem(),
                displayBox.getSelectedItem(),
                gpuBox.getSelectedItem(),
                webcamBox.getSelectedItem(),
                officeBox.getSelectedItem()
        );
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
