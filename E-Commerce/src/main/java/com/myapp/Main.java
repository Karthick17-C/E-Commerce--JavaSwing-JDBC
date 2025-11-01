package com.myapp;

import javax.swing.SwingUtilities;
import com.myapp.db.DBUtils;
import com.myapp.ui.HomePage;

public class Main {
    public static void main(String[] args) {
        DBUtils.initializeDatabase();
        SwingUtilities.invokeLater(HomePage::new);
    }
}