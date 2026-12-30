Feature: Login Funtionality

  Background: Given user launches Amazon Page

  Scenario: Search for Laptop and Verify
    When user search for "Laptop"
    Then user should see search result for "Laptop"

  Scenario Outline: search for Multiple product
    When user search for "<ProductName>"
    Then user should see search result for "<ProductName>"

    Examples:
      | ProductName |
      | Mobile      |
      | Laptop      |
      | HeadPhone   |

  Scenario: Search fof Laptop and verify search box contains entered value
    When user search for "Laptop"
    Then search box should contain the entered value "Laptop"

  Scenario: Filter search by HP Product
    When user search for "Laptop"
    And user filters search result by HP brand
    Then only HP products should be displayed

  Scenario: sort search result by low to high
    When user search for "Laptop"
    And user filters search result by HP brand
    And user sorts search result by Price Low and High
    Then product should be sorted from low to high price
    And user clicks on the first product and swich to the new tab
    And user clicks on ADD to cart button
    
  Scenario: s sort search result by high and Low
   When user search for "Laptop"
   And user sorts search result by Price High and Low
   Then product should be sorted from high to low price
   
   Scenario: sort search result by Newest Arrivals
   When user search for "Laptop"
   And user sorts search result by Newest Arrivals
   Then Newest Arrivals option should be applied and Product Refreshed

