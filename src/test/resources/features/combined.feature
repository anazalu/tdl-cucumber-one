Feature: Combined FE and BE tests

  Background:
    Given I am on the Automation Exercise front page

#  Scenario: Adding multiple products to Cart
#    When I add these items to cart
#      | Blue Top      |
#      | Men Tshirt    |
#      | Winter Top    |
#      | Stylish Dress |
#    Then I should have the items in cart
#      | Blue Top      |
#      | Men Tshirt    |
#      | Winter Top    |
#      | Stylish Dress |

  Scenario: Adding a comment to a product
    When user goes to product 1
    And user requests comments from API
    And user submits comments
    Then message is displayed
