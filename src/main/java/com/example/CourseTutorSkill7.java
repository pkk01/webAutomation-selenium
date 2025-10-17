package com.example;

import java.sql.*;
import java.util.Scanner;

public class CourseTutorSkill7 {

    public static void main(String[] args) {

        // MySQL DB connection details
        String url = "jdbc:mysql://localhost:3306/qadbt";
        String user = "root";
        String password = "admin123";

        Scanner scanner = new Scanner(System.in);

        try (Connection conn = DriverManager.getConnection(url, user, password)) {

            while (true) {
                System.out.print("Enter Student ID: ");
                int studentId = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                // Check if ID exists
                String checkQuery = "SELECT * FROM Student WHERE Student_ID = ?";
                PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
                checkStmt.setInt(1, studentId);
                ResultSet rs = checkStmt.executeQuery();

                if (rs.next()) {
                    System.out.println("Student ID found. Please enter the details.");

                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Enter Date of Birth (YYYY-MM-DD): ");
                    String dob = scanner.nextLine();

                    // Update query
                    String updateQuery = "UPDATE Student SET Student_Name = ?, Email = ?, Date_of_Birth = ? WHERE Student_ID = ?";
                    PreparedStatement updateStmt = conn.prepareStatement(updateQuery);
                    updateStmt.setString(1, name);
                    updateStmt.setString(2, email);
                    updateStmt.setDate(3, Date.valueOf(dob)); 
                    updateStmt.setInt(4, studentId);

                    int rowsUpdated = updateStmt.executeUpdate();

                    if (rowsUpdated > 0) {
                        System.out.println("Student details updated successfully.\n");
                    } else {
                        System.out.println("Update failed.\n");
                    }

                } else {
                    System.out.println("Student ID not found in database.\n");
                }

                System.out.print("Do you want to update another student? (yes/no): ");
                String continueInput = scanner.nextLine();

                if (!continueInput.equalsIgnoreCase("yes")) {
                    break;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

