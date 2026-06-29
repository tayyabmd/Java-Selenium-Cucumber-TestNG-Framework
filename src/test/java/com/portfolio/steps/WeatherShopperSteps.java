package com.portfolio.steps;

import com.portfolio.driver.DriverFactory;
import com.portfolio.pages.CartPage;
import com.portfolio.pages.HomePage;
import com.portfolio.pages.ProductsPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Map;

import static org.testng.Assert.assertTrue;

public class WeatherShopperSteps {
    private final HomePage home = new HomePage(DriverFactory.get());
    private final ProductsPage products = new ProductsPage(DriverFactory.get());
    private final CartPage cart = new CartPage(DriverFactory.get());
    private String department;

    @Given("I am on the Weather Shopper home page")
    public void open() { home.open(); }

    @When("I choose the department based on temperature")
    public void choose() { department = home.chooseDepartment(); }

    @When("I add the two cheapest required products to the cart")
    public void add() {
        if ("moisturizer".equals(department)) {
            products.addCheapest("aloe");
            products.addCheapest("almond");
        } else {
            products.addCheapest("spf-50");
            products.addCheapest("spf-30");
        }
        products.goToCart();
    }

    @And("I proceed to checkout and pay with the test card")
    public void pay() {
        cart.payWithCard();
        cart.completeStripeCheckout(Map.of(
                "email", "example@gmail.com",
                "card", "4242424242424242",
                "expiry", "1234",
                "cvc", "123",
                "zip", "12345"));
    }

    @Then("I should see PAYMENT SUCCESS")
    public void verify() { assertTrue(cart.isSuccess()); }
}
