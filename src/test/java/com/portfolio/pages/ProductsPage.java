package com.portfolio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductsPage {
    private final WebDriver driver;

    public ProductsPage(WebDriver driver) { this.driver = driver; }

    public void addCheapest(String keyword) {
        keyword = keyword.toLowerCase();
        List<WebElement> cards = driver.findElements(By.cssSelector(".text-center.col-4"));
        WebElement cheapest = null;
        int min = Integer.MAX_VALUE;
        for (WebElement card : cards) {
            String name = card.findElement(By.cssSelector("p.font-weight-bold")).getText().toLowerCase();
            if (!name.contains(keyword)) continue;
            int price = extractPrice(card);
            if (price < min) { min = price; cheapest = card; }
        }
        if (cheapest == null) throw new AssertionError("No product for: " + keyword);
        cheapest.findElement(By.tagName("button")).click();
    }

    private int extractPrice(WebElement card) {
        for (WebElement p : card.findElements(By.tagName("p"))) {
            if (p.getText().contains("Rs.")) return Integer.parseInt(p.getText().replaceAll("[^0-9]", ""));
        }
        return Integer.MAX_VALUE;
    }

    public void goToCart() {
        driver.findElement(By.xpath("//button[contains(.,'Cart')]")).click();
    }
}
