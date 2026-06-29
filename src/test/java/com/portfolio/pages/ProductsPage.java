package com.portfolio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ProductsPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final Pattern PRICE = Pattern.compile(",\\s*(\\d+)\\s*\\)");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Product name + price live in the Add button's onclick="addToCart('Name',price)".
    public void addCheapest(String keyword) {
        keyword = keyword.toLowerCase();
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".text-center.col-4")));
        List<WebElement> buttons = driver.findElements(By.cssSelector(".text-center.col-4 button"));
        WebElement cheapest = null;
        int min = Integer.MAX_VALUE;
        for (WebElement button : buttons) {
            String onclick = button.getAttribute("onclick");
            if (onclick == null || !onclick.toLowerCase().contains(keyword)) continue;
            Matcher m = PRICE.matcher(onclick);
            int price = m.find() ? Integer.parseInt(m.group(1)) : Integer.MAX_VALUE;
            if (price < min) { min = price; cheapest = button; }
        }
        if (cheapest == null) throw new AssertionError("No product for: " + keyword);
        cheapest.click();
        sleep(800); // let addToCart register
    }

    public void goToCart() {
        driver.findElement(By.xpath("//button[contains(.,'Cart')]")).click();
    }

    private static void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) { }
    }
}
