package com.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropBoxTesting {
    public static void main(String[] args) throws InterruptedException {
        // Setup WebDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            // Navigate to the sample page
            driver.get("https://testautomationpractice.blogspot.com/");
            driver.manage().window().maximize();


            WebElement dropdown = driver.findElement(By.id("country"));


            Select select = new Select(dropdown);


            select.selectByVisibleText("India");

            WebElement selectedOption = select.getFirstSelectedOption();
            System.out.println("Selected option: " + selectedOption.getText());





        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close the browser
            Thread.sleep(2000);
            driver.quit();
        }
    }
}