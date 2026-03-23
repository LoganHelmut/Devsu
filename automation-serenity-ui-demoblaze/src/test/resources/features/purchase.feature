#language:en
@FEATURE_purchase @regresion
Feature: Purchase
   
  @test_0001
  Scenario: Purchase two products
    Given  I open the website
    And  I add a product with the name "Samsung galaxy s6" to the cart
    And  I add a product with the name "Nokia lumia 1520" to the cart
    And I go to the menu "Cart"
    And I place an order
      | name   | country | city       | creditCard | month | year |
      | Helmut | Bolivia | Santa Cruz | 123456     | 3     | 2026 |
    When I complete the purchase
    Then I should see the message "Thank you for your purchase!"
    And I should see the datails of the purchase
      | amount   | cardNumber | name |
      | 1180 USD | 123456     | Helmut    |