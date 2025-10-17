package com.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomateERP {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver;
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://newerp.kluniversity.in/");
        Thread.sleep(2000);

        WebElement username = driver.findElement(By.id("loginFormUserNameID"));
        username.sendKeys("2300033813");
        WebElement password = driver.findElement(By.id("loginFormPasswordID"));
        password.sendKeys("Pratham@KLERP89");
        // Wait for manually enter captcha
        Thread.sleep(7000);
        WebElement loginButton = driver.findElement(By.name("login-button"));
        loginButton.click();

        WebElement myCGPA = driver.findElement(By.xpath("//a[@href='/index.php?r=studentinfo%2Fstudentendexamresult%2Fsearchgetmycgpa']"));
        myCGPA.click();


    }
}
