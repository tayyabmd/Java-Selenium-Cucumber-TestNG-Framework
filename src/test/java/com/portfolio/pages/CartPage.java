package com.portfolio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class CartPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void payWithCard() {
        // Stripe injects one or more "Pay with Card" nodes; click the visible one.
        By locator = By.xpath("//*[contains(text(),'Pay with Card')]");
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        List<WebElement> nodes = driver.findElements(locator);
        for (WebElement node : nodes) {
            if (node.isDisplayed()) {
                node.click();
                return;
            }
        }
        throw new AssertionError("No visible 'Pay with Card' button found");
    }

    public void completeStripeCheckout(Map<String, String> card) {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
                By.cssSelector("iframe[name='stripe_checkout_app']")));
        typeSlow("email", card.get("email"));
        typeSlow("card_number", card.get("card"));
        typeSlow("cc-exp", card.get("expiry"));
        typeSlow("cc-csc", card.get("cvc"));
        typeSlow("billing-zip", card.get("zip"));
        driver.findElement(By.id("submitButton")).click();
        driver.switchTo().defaultContent();
    }

    // Stripe's formatted inputs drop characters when typed too fast.
    private void typeSlow(String id, String value) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(By.id(id)));
        for (char c : value.toCharArray()) {
            field.sendKeys(String.valueOf(c));
            try { Thread.sleep(80); } catch (InterruptedException ignored) { }
        }
    }

    public boolean isSuccess() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'PAYMENT SUCCESS')]"))).isDisplayed();
    }
}
