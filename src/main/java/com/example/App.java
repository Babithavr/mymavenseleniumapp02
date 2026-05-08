package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class App {

    public static void main(String[] args) throws InterruptedException {

        // Chrome options for Jenkins/Linux
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        WebDriver driver = new ChromeDriver(options);

        // Open website
        driver.get("https://automationexercise.com/");
        driver.manage().window().maximize();

        Thread.sleep(5000);

        // Close ad popup if present
        try {
            driver.findElement(By.cssSelector(".grippy-host")).click();
            System.out.println("Popup closed");
        } catch (Exception e) {
            System.out.println("Popup not found");
        }

        Thread.sleep(3000);

        // Click first product Add to Cart
        driver.findElement(By.xpath("(//a[contains(text(),'Add to cart')])[1]")).click();

        Thread.sleep(5000);

        // Click Continue Shopping
        driver.findElement(By.xpath("//button[contains(text(),'Continue Shopping')]")).click();

        System.out.println("Blue Top added to cart successfully");

        Thread.sleep(3000);

        // Close browser
        driver.quit();
    }
}
