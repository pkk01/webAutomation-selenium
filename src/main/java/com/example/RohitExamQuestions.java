package com.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RohitExamQuestions {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Search an element");
        WebDriver driver;
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
        driver.findElement(By.className("a-button-text")).click();

        // Task 1
//       get the title of page

        String title = driver.getTitle();
        System.out.println("Title of the page is: " + title);

        // Task 2
        // Verify the Product_Id to display the product.

        String productId = "B0D7PXC95D";
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("laptop");
        driver.findElement(By.id("nav-search-submit-button")).click();
        System.out.println(driver.findElement(By.id("twotabsearchtextbox")));

        // Task3
//        Select one category of your choice with the help of a search bar to categorize the
//        Products.
    

        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("laptop");
        driver.findElement(By.id("nav-search-submit-button")).click();


        // Task 4
//        Check where the scrolling bar is working or not?

        JavascriptExecutor js = (JavascriptExecutor) driver;

        for (int i = 0; i < 5; i++) {
            js.executeScript("window.scrollBy(0, 1000)");
            Thread.sleep(500);
        }


        Thread.sleep(3000);
        for (int i = 5; i >= 0; i++) {
            js.executeScript("window.scrollBy(0, -1000)");
            Thread.sleep(500);
        }

    }
}
