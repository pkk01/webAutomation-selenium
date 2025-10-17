package com.example;

import java.sql.*;
import java.util.Scanner;

public class Skill8Wildlife {

    // Database connection details
    static final String DB_URL = "jdbc:mysql://localhost:3306/qadbt";
    static final String USER = "root"; // Change as per your MySQL configuration
    static final String PASS = "admin123"; // Change as per your MySQL configuration

    public static void main(String[] args) {

        // Establish database connection
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {

            // Create table if it does not exist
            String createTableQuery = "CREATE TABLE IF NOT EXISTS species (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "name VARCHAR(255) NOT NULL, " +
                    "category VARCHAR(50) NOT NULL, " +
                    "image VARCHAR(255) NOT NULL, " +
                    "descriptionFile VARCHAR(255) NOT NULL)";
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate(createTableQuery);
            }

            // Read user input
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter species name: ");
            String name = scanner.nextLine();

            System.out.print("Enter category (animal/plant): ");
            String category = scanner.nextLine();

            System.out.print("Enter the path of the image (.jpg): ");
            String imagePath = scanner.nextLine();

            System.out.print("Enter the path of the description file (.txt): ");
            String descriptionFilePath = scanner.nextLine();

            // Insert species data into the database
            String insertQuery = "INSERT INTO species (name, category, image, descriptionFile) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(insertQuery)) {
                pstmt.setString(1, name);
                pstmt.setString(2, category);
                pstmt.setString(3, imagePath);
                pstmt.setString(4, descriptionFilePath);

                int rowsAffected = pstmt.executeUpdate();
                if (rowsAffected > 0) {
                    System.out.println("Species information has been saved successfully.");
                } else {
                    System.out.println("Failed to save species information.");
                }
            }
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
        }
    }
}

