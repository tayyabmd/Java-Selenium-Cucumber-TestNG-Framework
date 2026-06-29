package com.portfolio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Map;

public class CartPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void payWithCard() {
        driver.findElement(By.xpath("//button[contains(.,'Pay with Card')]")).click();
    }

    public void completeStripeCheckout(Map<String, String> card) {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
                By.cssSelector("iframe[name='stripe_checkout_app']")));
        driver.findElement(By.id("email")).sendKeys(card.get("email"));
        driver.findElement(By.id("card_number")).sendKeys(card.get("card"));
        driver.findElement(By.id("cc-exp")).sendKeys(card.get("expiry"));
        driver.findElement(By.id("cc-csc")).sendKeys(card.get("cvc"));
        driver.findElement(By.id("billing-zip")).sendKeys(card.get("zip"));
        driver.findElement(By.xpath("//button[contains(.,'Pay')]")).click();
        driver.switchTo().defaultContent();
    }

    public boolean isSuccess() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'PAYMENT SUCCESS')]"))).isDisplayed();
    }
}
