#language:en
@FEATURE_pet @regresion
Feature: Create a pet

  @test_0001
  Scenario: Create a pet and update the status to sold
    Given  I have created a pet with status "available"
    And I have requested the pet with the id generated
    And I have updated the pet name to "Lou" and the status to "sold"
    When I request the datails of a pets with status "sold"
    Then  I should see the details of the updated pet