package com.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.util.List;

public class DynamicLocatorExample {
    public static void main(String[] args) {
        WebDriver driver;
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        // Open the GitHub login page
        driver.get("https://www.github.com/login");

        // Print the title of the page
        System.out.println(driver.getTitle());

        // Use dynamic locators based on different conditions
        String usernameLocator = "login_field";  // Could be dynamically set from a config file or input
        String passwordLocator = "password";    // Same for the password locator

        // Find the username and password fields dynamically
        WebElement usernameField = driver.findElement(By.id(usernameLocator));
        usernameField.sendKeys("ancd@kluniversity.in");
        highlight(driver, usernameField, "yellow", "red");

        WebElement passwordField = driver.findElement(By.name(passwordLocator));
        passwordField.sendKeys("welcome");
        highlight(driver, passwordField, "blue", "green");

        // Find the logo dynamically, could be based on the CSS class name or another attribute
        WebElement logo = driver.findElement(By.className("header-logo"));
        highlight(driver, logo, "pink", "orange");

        // Dynamically locate and click the "Create an account" link
        WebElement createAccountLink = driver.findElement(By.partialLinkText("Create an account"));
        createAccountLink.click();

        // Highlight the <h1> element dynamically
        WebElement heading = driver.findElement(By.tagName("h1"));
        highlight(driver, heading, "cyan", "purple");

        // Example of dynamic interactions with multiple elements (e.g., a list of links)
        List<WebElement> links = driver.findElements(By.tagName("a"));
        for (WebElement link : links) {
            if (link.getText().contains("GitHub")) {  // Only highlight links containing "GitHub"
                highlight(driver, link, "lightgreen", "darkblue");
            }
        }
    }

    // Dynamic method to highlight an element with customizable colors
    public static void highlight(WebDriver driver, WebElement element, String bgColor, String borderColor) {
        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        jsExecutor.executeScript("arguments[0].setAttribute('style', 'background: " + bgColor + "; border: 2px solid " + borderColor + ";');", element);
    }
}
