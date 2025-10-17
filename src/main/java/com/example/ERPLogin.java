package com.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ERPLogin {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://newerp.kluniversity.in/index.php");
        WebElement loginButton = driver.findElement(By.cssSelector(".btn.btn-link.tcrudjax"));
        loginButton.click();
        WebElement usernameField = driver.findElement(By.id("loginFormUserNameID"));
        WebElement passwordField = driver.findElement(By.id("loginFormPasswordID"));
        WebElement captchaField = driver.findElement(By.id("loginFormCaptcha"));
        WebElement checkbox = driver.findElement(By.name("login-button"));

        usernameField.sendKeys("2300033813");
        passwordField.sendKeys("pratham123");
        captchaField.sendKeys("klgedg");

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        driver.quit();
    }
}