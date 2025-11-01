package com.myapp.ui;

import javax.swing.*;
import java.awt.*;
import com.myapp.db.DBUtils;

public class OrderConfirmationPage extends JFrame {

    private JFrame previousFrame;

    public OrderConfirmationPage(String productName, String customizationDetails, int totalPrice, JFrame prev) {
        this.previousFrame = prev;

        setTitle("Review & Confirm");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setResizable(false);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(createHeaderPanel("SPARK"), BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("Please review your customization and confirm your order");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(title);
        centerPanel.add(Box.createVerticalStrut(20));

    String sanitizedDetails = customizationDetails.replaceFirst("(?m)^Product:\\s*.*\\n?", "");
    String htmlDetails = String.format(
        "<html><div style='text-align:left'><b>Product:</b> %s<br/><br/>%s<br/><br/><b>Total Price:</b> Rs. %,d</div></html>",
        productName,
        sanitizedDetails.replace("\n", "<br/>"),
        totalPrice
    );
        JLabel detailsLabel = new JLabel(htmlDetails);
        detailsLabel.setFont(new Font("Monospaced", Font.PLAIN, 14));
        detailsLabel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        detailsLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        detailsLabel.setHorizontalAlignment(SwingConstants.LEFT);
        detailsLabel.setOpaque(true);
        detailsLabel.setBackground(Color.WHITE);
        detailsLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        centerPanel.add(detailsLabel);
        centerPanel.add(Box.createVerticalStrut(20));

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));
        form.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel nameLbl = new JLabel("Full Name:");
        JTextField nameField = new JTextField();
        JLabel emailLbl = new JLabel("Email:");
        JTextField emailField = new JTextField();
        JLabel addrLbl = new JLabel("Shipping Address:");
        JTextField addrField = new JTextField();
        JLabel contactLbl = new JLabel("Contact Number:");
        JTextField contactField = new JTextField();
        JLabel altContactLbl = new JLabel("Alternate Number:");
        JTextField altContactField = new JTextField();
        form.add(nameLbl); form.add(nameField);
        form.add(emailLbl); form.add(emailField);
        form.add(addrLbl); form.add(addrField);
        form.add(contactLbl); form.add(contactField);
        form.add(altContactLbl); form.add(altContactField);
        centerPanel.add(form);
        centerPanel.add(Box.createVerticalStrut(20));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 24, 10));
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

    JButton confirmButton = new JButton("Confirm Order");
    confirmButton.setBackground(new Color(40, 180, 99)); // Keep green as requested
    confirmButton.setForeground(Color.WHITE);
    confirmButton.setFont(new Font("Arial", Font.BOLD, 16));
    confirmButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
    confirmButton.setFocusPainted(false);
    confirmButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    confirmButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String address = addrField.getText().trim();
            String contact = contactField.getText().trim();
            String alternate = altContactField.getText().trim();
            if (name.isEmpty() || email.isEmpty() || address.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all customer details.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (contact.isEmpty() || alternate.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please provide both contact and alternate numbers.", "Error", JOptionPane.ERROR_MESSAGE);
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

            int orderId = DBUtils.insertOrder(name, email, address, customizationDetails, totalPrice, contact, alternate);
            if (orderId == -1) {
                JOptionPane.showMessageDialog(this, "Failed to confirm order.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            getContentPane().remove(centerPanel);

            JPanel finalPanel = new JPanel();
            finalPanel.setLayout(new BoxLayout(finalPanel, BoxLayout.Y_AXIS));
            finalPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

            JLabel confirmTitle = new JLabel("Order Confirmed Successfully! ");
            confirmTitle.setFont(new Font("Arial", Font.BOLD, 26));
            confirmTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
            finalPanel.add(confirmTitle);
            finalPanel.add(Box.createVerticalStrut(15));

            String orderDetails = DBUtils.getOrderDetails(orderId);
            JLabel orderLabel = new JLabel(orderDetails);
            orderLabel.setFont(new Font("Monospaced", Font.PLAIN, 14));
            orderLabel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
            orderLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            orderLabel.setHorizontalAlignment(SwingConstants.LEFT);
            orderLabel.setOpaque(true);
            orderLabel.setBackground(Color.WHITE);
            orderLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
            finalPanel.add(orderLabel);
            finalPanel.add(Box.createVerticalStrut(20));

            JButton homeButton = new JButton("Back to Home");
            homeButton.setFont(new Font("Arial", Font.BOLD, 14));
            homeButton.setBackground(Color.BLACK);
            homeButton.setForeground(Color.WHITE);
            homeButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
            homeButton.setFocusPainted(false);
            homeButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            homeButton.addActionListener(ev -> { new HomePage(); dispose(); });
            homeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
            finalPanel.add(homeButton);

            add(finalPanel, BorderLayout.CENTER);
            
            add(createFooterPanel("Official website of SPARK"), BorderLayout.SOUTH);
            
            revalidate();
            repaint();
        });

        buttons.add(backButton);
        buttons.add(confirmButton);
        centerPanel.add(buttons);

        add(centerPanel, BorderLayout.CENTER);
        setVisible(true);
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

    public OrderConfirmationPage(int orderId, JFrame prev) {
        this.previousFrame = prev;
        setTitle("Order Confirmed!");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setResizable(false);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        add(createHeaderPanel("SPARK"), BorderLayout.NORTH);
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        JLabel confirmTitle = new JLabel("Order Confirmed Successfully!");
        confirmTitle.setFont(new Font("Arial", Font.BOLD, 28));
        confirmTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        centerPanel.add(confirmTitle);
        centerPanel.add(Box.createVerticalStrut(20));
        String orderDetails = DBUtils.getOrderDetails(orderId);
        JLabel detailsLabel = new JLabel(orderDetails, SwingConstants.CENTER);
        detailsLabel.setFont(new Font("Monospaced", Font.PLAIN, 16));
        detailsLabel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        detailsLabel.setHorizontalAlignment(SwingConstants.LEFT);
        centerPanel.add(detailsLabel);
        centerPanel.add(Box.createVerticalStrut(30));
    JButton homeButton = new JButton("Continue Shopping");
    homeButton.setFont(new Font("Arial", Font.BOLD, 14));
    homeButton.setBackground(Color.BLACK);
    homeButton.setForeground(Color.WHITE);
    homeButton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
    homeButton.setFocusPainted(false);
    homeButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        homeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        homeButton.addActionListener(e -> { new HomePage(); dispose(); });
        centerPanel.add(homeButton);
        add(centerPanel, BorderLayout.CENTER);
        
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
}
