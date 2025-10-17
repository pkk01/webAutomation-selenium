package com.example;

import java.sql.*;
import java.util.Scanner;

public class skill8 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String host = "localhost";
            String port = "3306";
            Connection con = DriverManager.getConnection("jdbc:mysql://" + host + ":" + port + "/svv", "chetan", "3535");
            System.out.println("Connection Success");
            PreparedStatement pstmt = con.prepareStatement("INSERT INTO species (name, category, image_path, description) VALUES (?, ?, ?, ?)");
            System.out.println("Enter number of values to be inserted:");
            int n = s.nextInt();
            s.nextLine();
            for (int i = 0; i < n; i++) {
                System.out.println("Enter Name:");
                String name = s.nextLine();
                System.out.println("Enter Category:");
                String category = s.nextLine();
                System.out.println("Enter Image Path:");
                String imagePath = s.nextLine();
                System.out.println("Enter Description Text:");
                String description = s.nextLine();
                pstmt.setString(1, name);
                pstmt.setString(2, category);
                pstmt.setString(3, imagePath);
                pstmt.setString(4, description);
                pstmt.executeUpdate();
                System.out.println("Values inserted.");
            }
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM species");
            while (rs.next()) {
                System.out.println("-----");
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Image Path: " + rs.getString("image_path"));
                System.out.println("Description: " + rs.getString("description"));
            }
            System.out.println("Execution Completed!");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            s.close();
        }
    }
}