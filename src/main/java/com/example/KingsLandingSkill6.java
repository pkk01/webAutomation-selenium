package com.example;

import java.sql.*;
import java.util.Scanner;

public class KingsLandingSkill6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        String url = "jdbc:mysql://localhost:3306/qadbt";
        String user = "root";
        String password = "admin123";

        try (
                Connection conn = DriverManager.getConnection(url, user, password);
                Statement stmt = conn.createStatement()
        ) {

            System.out.print("Enter number of items Harisha bought: ");
            int itemCount = scanner.nextInt();
            scanner.nextLine();


            String insertSQL = "INSERT INTO sales (item_id, item_name, cost) VALUES (?, ?, ?)";
            PreparedStatement insertStmt = conn.prepareStatement(insertSQL);


            for (int i = 0; i < itemCount; i++) {
                System.out.println("Enter details for item " + (i + 1) + ":");

                System.out.print("Item ID: ");
                int itemId = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Item Name: ");
                String itemName = scanner.nextLine();

                System.out.print("Cost: ");
                double cost = scanner.nextDouble();


                insertStmt.setInt(1, itemId);
                insertStmt.setString(2, itemName);
                insertStmt.setDouble(3, cost);
                insertStmt.executeUpdate();
            }


            ResultSet rsItems = stmt.executeQuery("SELECT item_name, cost FROM sales");
            System.out.println("\nItems Harisha bought:");
            double manualTotal = 0;

            while (rsItems.next()) {
                String name = rsItems.getString("item_name");
                double cost = rsItems.getDouble("cost");
                manualTotal += cost;
                System.out.printf("- %s: ₹%.2f\n", name, cost);
            }


            ResultSet rsTotal = stmt.executeQuery("SELECT SUM(cost) AS total_cost FROM sales");
            if (rsTotal.next()) {
                double totalCost = rsTotal.getDouble("total_cost");
                System.out.printf("\nTotal cost from database: ₹%.2f\n", totalCost);
                System.out.printf("Manually calculated total: ₹%.2f\n", manualTotal);

                if (Math.abs(totalCost - manualTotal) < 0.01) {
                    System.out.println("Total cost is correct.");
                } else {
                    System.out.println("Total cost does NOT match!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

