package com.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Welcome1 {
    public static void main(String[] args) {
        System.out.println("Welcome to Java Programming!");
        WebDriver driver;

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.kluniversity.in/");

//        driver.quit();
    }
}
