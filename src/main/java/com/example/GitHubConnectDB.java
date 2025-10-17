package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.sql.ResultSet;
import java.sql.Statement;
import java.time.Duration;

public class GitHubConnectDB {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/qadbt";
        String user = "root";
        String password = "admin123";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            java.sql.Connection conn = java.sql.DriverManager.getConnection(url, user, password);
            if (conn != null) {
                Statement stmt = conn.createStatement();
                String query = "SELECT email, password FROM gitcred";
                ResultSet rs = stmt.executeQuery(query);
                while (rs.next()) {
                    String email = rs.getString("email");
                    String pswd = rs.getString("password");
                    System.out.println(email + " " + "****");

                    WebDriver driver = new ChromeDriver();
                    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                    driver.manage().window().maximize();
                    driver.get("https://github.com");
                    driver.findElement(By.linkText("Sign in")).click();
                    driver.findElement(By.id("login_field")).sendKeys(email);
                    driver.findElement(By.id("password")).sendKeys(pswd);
                    driver.findElement(By.name("commit")).click();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
