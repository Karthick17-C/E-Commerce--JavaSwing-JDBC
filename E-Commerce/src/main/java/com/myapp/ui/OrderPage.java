package com.myapp.ui;

import javax.swing.*;
import java.awt.*;
import com.myapp.db.DBUtils;

public class OrderPage extends JFrame {

    private JTextField nameField, emailField, addressField;
    private JTextField contactField, altContactField;
    private final String CUSTOMIZATION_DETAILS;
    private final int TOTAL_PRICE;
    

    public OrderPage(String productName, String details, int price, JFrame prev) {
    
        this.CUSTOMIZATION_DETAILS = details;
        this.TOTAL_PRICE = price;
    

        setTitle("Finalize Order");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setResizable(false);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(createHeaderPanel("SPARK"), BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 20));
        formPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        nameField = createField(formPanel, "Full Name:");
        emailField = createField(formPanel, "Email:");
        addressField = createField(formPanel, "Shipping Address:");
    contactField = createField(formPanel, "Contact Number:");
    altContactField = createField(formPanel, "Alternate Number:");

        JLabel summaryLabel = new JLabel("Total Price: " + String.format("Rs. %,d", TOTAL_PRICE), SwingConstants.CENTER);
        summaryLabel.setFont(new Font("Arial", Font.BOLD, 20));
        formPanel.add(new JLabel(""));
        formPanel.add(summaryLabel);

        JButton confirmButton = new JButton("Place Order");
        confirmButton.setFont(new Font("Arial", Font.BOLD, 18));
        confirmButton.setBackground(new Color(40, 180, 99));
        confirmButton.setForeground(Color.WHITE);
        confirmButton.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        confirmButton.addActionListener(e -> placeOrder());

    JPanel bottomPanel = new JPanel(new BorderLayout());
    bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 50, 10, 50));
    bottomPanel.add(confirmButton, BorderLayout.CENTER);

    JPanel centerStack = new JPanel();
    centerStack.setLayout(new BoxLayout(centerStack, BoxLayout.Y_AXIS));
    centerStack.setBorder(BorderFactory.createEmptyBorder(10, 40, 0, 40));

    JPanel summaryPanel = createLeftAlignedSummaryPanel(CUSTOMIZATION_DETAILS);
    centerStack.add(summaryPanel);
    centerStack.add(Box.createVerticalStrut(10));

    formPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
    centerStack.add(formPanel);

    add(centerStack, BorderLayout.CENTER);
    JPanel southContainer = new JPanel(new BorderLayout());
    southContainer.add(bottomPanel, BorderLayout.CENTER);
    southContainer.add(createFooterPanel("Official website of SPARK"), BorderLayout.SOUTH);
    add(southContainer, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel createLeftAlignedSummaryPanel(String details) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Selected Configuration"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 8, 4, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String[] lines = details.split("\n");
        int row = 0;
        for (String line : lines) {
            if (line == null) continue;
            int idx = line.indexOf(':');
            if (idx <= 0) continue;
            String key = line.substring(0, idx).trim();
            String value = line.substring(idx + 1).trim();
            if (key.equalsIgnoreCase("Product")) continue; // avoid duplicate product line

            JLabel keyLbl = new JLabel(key + ":");
            keyLbl.setFont(new Font("Arial", Font.BOLD, 16));
            keyLbl.setHorizontalAlignment(SwingConstants.LEFT);

            JLabel valLbl = new JLabel(value);
            valLbl.setFont(new Font("Arial", Font.PLAIN, 16));
            valLbl.setHorizontalAlignment(SwingConstants.LEFT);

            gbc.gridx = 0; gbc.gridy = row; gbc.weightx = 0.2; gbc.anchor = GridBagConstraints.WEST;
            panel.add(keyLbl, gbc);
            gbc.gridx = 1; gbc.gridy = row; gbc.weightx = 0.8; gbc.anchor = GridBagConstraints.WEST;
            panel.add(valLbl, gbc);
            row++;
        }

        return panel;
    }

    private JTextField createField(JPanel panel, String label) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Arial", Font.PLAIN, 18));
        JTextField field = new JTextField(20);
        field.setFont(new Font("Arial", Font.PLAIN, 18));
        panel.add(lbl);
        panel.add(field);
        return field;
    }

    private void placeOrder() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressField.getText().trim();
        String contact = contactField.getText().trim();
        String alternate = altContactField.getText().trim();

        if (name.isEmpty() || email.isEmpty() || address.isEmpty() || contact.isEmpty() || alternate.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields including contact numbers.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!isValidName(name)) {
            JOptionPane.showMessageDialog(this, "Invalid name", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!isValidEmail(email)) {
            JOptionPane.showMessageDialog(this, "Invalid email", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!isValidAddress(address)) {
            JOptionPane.showMessageDialog(this, "Invalid address", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        if (!isValidPhone(contact) || !isValidPhone(alternate)) {
            JOptionPane.showMessageDialog(this, "Invalid phone number(s). No space allowed", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String normContact = normalizePhoneTo10(contact);
        String normAlternate = normalizePhoneTo10(alternate);
        if (normContact.equals(normAlternate)) {
            JOptionPane.showMessageDialog(this, "Contact and Alternate numbers must be different.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int orderId = DBUtils.insertOrder(name, email, address, CUSTOMIZATION_DETAILS, TOTAL_PRICE, contact, alternate);

        if (orderId != -1) {
            new OrderConfirmationPage(orderId, OrderPage.this);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to place order. Database error.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean isValidName(String name) {
        return name.matches("^[A-Za-z]+(?:\\s+[A-Za-z]+)*$");
    }
    private boolean isValidEmail(String email) {
        String e = email.toLowerCase();
        return e.matches("^[a-z0-9]+@[a-z]+\\.com$");
    }
    private boolean isValidAddress(String address) {
        return address.matches("^(?=.*[A-Za-z])[A-Za-z0-9\\s]+$");
    }
    private boolean isValidPhone(String phone) {
        return phone.matches("^(\\+\\d{1,3})?\\d{10}$");
    }
    private String normalizePhoneTo10(String phone) {
        String digits = phone.replaceAll("\\D", "");
        if (digits.length() <= 10) return digits;
        return digits.substring(digits.length() - 10);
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
