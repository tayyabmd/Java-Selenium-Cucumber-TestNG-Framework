package com.portfolio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private final WebDriver driver;

    public HomePage(WebDriver driver) { this.driver = driver; }

    public void open() { driver.get("https://weathershopper.pythonanywhere.com/"); }

    public int temperature() {
        String text = driver.findElement(By.id("temperature")).getText();
        return Integer.parseInt(text.replaceAll("[^0-9-]", ""));
    }

    public String chooseDepartment() {
        if (temperature() < 19) {
            driver.findElement(By.xpath("//button[contains(.,'Buy moisturizers')]")).click();
            return "moisturizer";
        }
        driver.findElement(By.xpath("//button[contains(.,'Buy sunscreens')]")).click();
        return "sunscreen";
    }
}
