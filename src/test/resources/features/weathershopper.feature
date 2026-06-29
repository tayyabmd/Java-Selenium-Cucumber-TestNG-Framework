Feature: Weather Shopper purchase
  As a shopper I buy weather-appropriate products and pay via Stripe

  Scenario: Buy cheapest products and complete Stripe checkout
    Given I am on the Weather Shopper home page
    When I choose the department based on temperature
    And I add the two cheapest required products to the cart
    And I proceed to checkout and pay with the test card
    Then I should see PAYMENT SUCCESS
