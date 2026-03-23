#language:en
@FEATURE_home @regresion
Feature: Home

  @test_0002
  Scenario: Sign up with valid data
    Given  I open the website
    And I go to the menu "Sign up"
    When I sign up with user "Helmut" and password "123456"
    Then I should see an alert with the message "Sign up successful."