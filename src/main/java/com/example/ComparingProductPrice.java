package com.example;



import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;

public class ComparingProductPrice
{
    public static void main(String[] args) throws IOException
    {
        System.out.println("Comparing a product in different websites and taking Screenshot of the result");
        WebDriver driver;
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://pricee.com/");
        driver.findElement(By.id("txtwherebuySearch")).sendKeys("yoga mat");
        driver.findElement(By.cssSelector("i.sprite[ng-click=\"submit('submit')\"]")).click();
        TakesScreenshot ts=(TakesScreenshot)driver;
        File file=ts.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(file, new File("./Screenshots/Image1.png"));
    }
}