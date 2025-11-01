package com.myapp.db;

import java.sql.*;

public class DBUtils {

    public static void initializeDatabase() {
    String createOrdersSQL = "CREATE TABLE IF NOT EXISTS orders (" +
                "order_id INT PRIMARY KEY AUTO_INCREMENT," +
                "customer_name VARCHAR(255) NOT NULL," +
                "customer_email VARCHAR(255) NOT NULL," +
                "customer_address TEXT," +
                "customization_details TEXT NOT NULL," +
        "total_price INT NOT NULL," +
        "contact_number VARCHAR(50) NOT NULL," +
        "alternate_number VARCHAR(50) NOT NULL," +
                "order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                ") ENGINE=InnoDB;";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(createOrdersSQL);
        System.out.println("Database table ready (orders).");

            // Best-effort migration for existing databases missing new columns
            try {
                stmt.execute("ALTER TABLE orders ADD COLUMN contact_number VARCHAR(50) NOT NULL");
            } catch (SQLException ignore) {}
            try {
                stmt.execute("ALTER TABLE orders ADD COLUMN alternate_number VARCHAR(50) NOT NULL");
            } catch (SQLException ignore) {}
        } catch (SQLException e) {
            System.err.println("Database initialization error: " + e.getMessage());
        }
    }

    public static int insertOrder(String name, String email, String address, String details, int price) {
        // Backward-compatible overload: no phone numbers provided
        return insertOrder(name, email, address, details, price, "", "");
    }

    public static int insertOrder(String name, String email, String address, String details, int price, String contactNumber, String alternateNumber) {
        String sql = "INSERT INTO orders(customer_name, customer_email, customer_address, customization_details, total_price, contact_number, alternate_number) VALUES(?,?,?,?,?,?,?)";
        int orderId = -1;
        try (Connection conn = DBConnection.getConnection()) {
            orderId = executeOrderInsert(conn, sql, name, email, address, details, price, contactNumber, alternateNumber);
        } catch (SQLException e) {
            System.err.println("Error inserting order: " + e.getMessage());
        }
        return orderId;
    }

    private static int executeOrderInsert(Connection conn, String sql,
                                          String name, String email, String address, String details, int price,
                                          String contactNumber, String alternateNumber) throws SQLException {
        try (PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, address);
            pstmt.setString(4, details);
            pstmt.setInt(5, price);
            pstmt.setString(6, contactNumber);
            pstmt.setString(7, alternateNumber);
            pstmt.executeUpdate();
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
            return -1;
        } catch (SQLException e) {
            // If columns don't exist yet, add them and retry once
            String msg = e.getMessage() == null ? "" : e.getMessage().toLowerCase();
            if (msg.contains("unknown column") && msg.contains("contact_number")) {
                try (Statement alter = conn.createStatement()) {
                    try { alter.execute("ALTER TABLE orders ADD COLUMN contact_number VARCHAR(50) NOT NULL"); } catch (SQLException ignore) {}
                    try { alter.execute("ALTER TABLE orders ADD COLUMN alternate_number VARCHAR(50) NOT NULL"); } catch (SQLException ignore) {}
                }
                // retry once after migration
                try (PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                    pstmt.setString(1, name);
                    pstmt.setString(2, email);
                    pstmt.setString(3, address);
                    pstmt.setString(4, details);
                    pstmt.setInt(5, price);
                    pstmt.setString(6, contactNumber);
                    pstmt.setString(7, alternateNumber);
                    pstmt.executeUpdate();
                    try (ResultSet rs = pstmt.getGeneratedKeys()) {
                        if (rs.next()) return rs.getInt(1);
                    }
                    return -1;
                }
            }
            throw e;
        }
    }

    // Removed customization table helpers as customizations are not stored; selected options are shown directly on the confirmation page.

    public static String getOrderDetails(int orderId) {
        String sql = "SELECT * FROM orders WHERE order_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, orderId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
            String contact = "";
            String alternate = "";
            try { contact = rs.getString("contact_number"); } catch (SQLException ignore) {}
            try { alternate = rs.getString("alternate_number"); } catch (SQLException ignore) {}

            return String.format(
                "<html><b>Order ID:</b> %d<br/>" +
                    "<b>Customer:</b> %s (%s)<br/>" +
                    "<b>Contact:</b> %s<br/>" +
                    "<b>Alternate:</b> %s<br/>" +
                    "<b>Shipping:</b> %s<br/>" +
                    "<b>Customizations:</b> %s<br/>" +
                    "<b>Total Price:</b> Rs. %,d</html>",
                rs.getInt("order_id"),
                rs.getString("customer_name"),
                rs.getString("customer_email"),
                contact == null ? "" : contact,
                alternate == null ? "" : alternate,
                rs.getString("customer_address"),
                rs.getString("customization_details").replace("\n", "<br/>&nbsp;&nbsp;&nbsp;"),
                rs.getInt("total_price")
            );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving order: " + e.getMessage());
        }
        return "Order details not found for ID: " + orderId;
    }
}
