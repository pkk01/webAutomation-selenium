package com.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class StaticLocatorExample {
    public static void main(String[] args) {

        WebDriver driver;
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        // Open the GitHub login page
        driver.get("https://www.github.com/login");

        // Print the title of the page
        System.out.println(driver.getTitle());

        // Locate and interact with elements statically
        WebElement usernameField = driver.findElement(By.id("login_field"));
        usernameField.sendKeys("ancd@kluniversity.in");
        highlight(driver, usernameField);

        WebElement passwordField = driver.findElement(By.name("password"));
        passwordField.sendKeys("welcome");
        highlight(driver, passwordField);

        WebElement logo = driver.findElement(By.className("header-logo"));
        highlight(driver, logo);

        // Highlight "Create an account" link
        WebElement createAccountLink = driver.findElement(By.partialLinkText("Create an account"));
        createAccountLink.click();

        // Highlight the <h1> element on the next page
        WebElement heading = driver.findElement(By.tagName("h1"));
        highlight(driver, heading);
    }

    // Static method to highlight an element
    public static void highlight(WebDriver driver, WebElement element) {
        JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        jsExecutor.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", element);
    }
}
