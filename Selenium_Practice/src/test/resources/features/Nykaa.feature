Feature: Nykaa flow

    As a user , i want to go to Nykaa and search for a product and the product to cart,
    then i want to place the order successfully

    Background:
            Given Home page is open

    @smoke
    Scenario: To check the end to end flow
        When I search for "headphones"
        And I went to product page
        And I clicked on first product
        Then product display page opened
        And I added product to cart
        When I opened cart bag
