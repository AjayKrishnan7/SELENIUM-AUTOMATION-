package test;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import pagesRenamed.*;
import pagesRenamed.componments.ProductCard;
import support.Config;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static support.DriveFactory.createChromeDriver;

public class CatalogFlowTest{

    private static WebDriver driver;

    @BeforeEach
    void setup()
    {
        driver = createChromeDriver();
        driver.get(Config.catalogUrl());
    }


    @AfterEach
    void teardown()
    {
        if(driver!=null)
        {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Searching Product and Vieweing Product Card")
    void FullFlow()
    {
        CatalogPage catalog = new CatalogPage(driver);
        catalog.gotolocation();
        catalog.searchFor("headphones", "Showing 1 product");
        assertTrue(catalog.Cataloggettitle().toLowerCase().contains("catalog"));
        assertEquals(catalog.cataloggetCount(),"Showing 1 product");
        ProductCard productcard = new ProductCard(driver);
        List<WebElement> cards = productcard.cataloggetProductCard();
        for (WebElement card : cards)
        {
            assertTrue(card.getText().contains("headphones"));
        }
        String prodcardTitle = productcard.cataloggetProductCardTitle();
        assertEquals(prodcardTitle, "Noise Canceling Headphones");
        assertEquals(7999, productcard.cataloggetProductPriceValue());

        ProductPageRenamed product = catalog.catalogToProduct();
        assertEquals(product.addToCartTitle(),"Noise Canceling Headphones");
        CartPage cart = product.addToCart();


        cart.header().cartBadge().expectCount(1);

        assertAll(
                () -> assertEquals(1, cart.lineCount()),
                () -> assertFalse(cart.total().isBlank()));


        CheckoutPage checkout = cart.cartButton();

        checkout.placeorder();

    }

    @Test
    @DisplayName("Search wait for Catalog cards and Validates Matching Results")
    void searchShowsMatchingCards()
    {
        CatalogPage catalog = new CatalogPage(driver);
        catalog.searchFor("headphones","Showing 1 product");

        ProductCard productcard = new ProductCard(driver);
        List<WebElement> cards = productcard.cataloggetProductCard();
        assertEquals(1,cards.size(),"headphones search should return one classroom product");

        for(WebElement card : cards){
            String cardTitle = card.findElement(By.cssSelector("[data-test='product-title']")).getText();
            WebElement priceElement = card.findElement(By.cssSelector("[data-test='product-price']"));
            assertAll(
                    () -> assertTrue(cardTitle.toLowerCase().contains("headphone"), "unrelated result: " + cardTitle),
                    () -> assertTrue(priceElement.isDisplayed(), "price missing for: " + cardTitle)
            );
        }
    }

    @Test
    @DisplayName("Search with no Matching product shows an empty result message")
    void searchShowsEmptyStateForUnknownProduct()
    {
        CatalogPage catalog = new CatalogPage(driver);
        ProductCard productcard = new ProductCard(driver);
        catalog.searchFor("zzzz-not-a-product","Showing 0 products");
        WebElement emptySearch = catalog.emptySearch();
        assertAll(
                () -> assertTrue(productcard.cataloggetProductCard().isEmpty(),"cards should be hidden for empty search"),
                () -> assertEquals("No products found", emptySearch.findElement(
                        By.tagName("h2")).getText())
        );
    }
//
    @Test
    @DisplayName("Product detail opens and add-to-cart updates the cart badge")
    void detailAddTocartBadge()
    {
        CatalogPage catalog = new CatalogPage(driver);
        ProductCard productcard = new ProductCard(driver);
        ProductPageRenamed productpage = new ProductPageRenamed(driver);
        CartPage cartpage = new CartPage(driver);

        catalog.catalogToProduct();

        WebElement detailName = productcard.catalogproductName();
        assertAll(
                () -> assertTrue(driver.getCurrentUrl().contains("/product/")),
                () -> assertFalse(detailName.getText().isBlank())
        );

       productpage.addToCart();
        driver.getCurrentUrl().contains("/cart/");
        //wait.until(ExpectedConditions.textToBe(CART_COUNT, "1"));
        assertEquals(1, cartpage.lineCount());

    }

    @Test
    @DisplayName("Sort dropdown re-renders cards and prices become ascending")
    void SortLowToHighShowsAscendingPrices()
    {
        CatalogPage catalog = new CatalogPage(driver);
        ProductCard productcard = new ProductCard(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement oldFirstCard = productcard.cataloggetProductCard().get(0);
        new Select(catalog.filter()).selectByVisibleText("Price: Low to High");

        wait.until(ExpectedConditions.stalenessOf(oldFirstCard));
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.cssSelector("[data-test='product-card']"), 0));

        List<Integer> prices = driver.findElements(By.cssSelector("[data-test='product-price']")).stream()
                .map((element) -> Integer.parseInt(element.getText().replaceAll("[^0-9]", "")))
                .toList();

        assertEquals(prices.stream().sorted().toList(), prices);
    }
//
//    @Test
//    @DisplayName("Test 5: Hovering the cursor on product card and viewing it's QuickView")
//    void hoverShowsQuickViewMarker(){
//        WebElement firstcard= wait.until(ExpectedConditions.visibilityOfElementLocated(PRODUCT_CARD));
//
//        new Actions(driver).moveToElement(firstcard).perform();
//
//        wait.until((ignored)-> firstcard.findElement(QUICK_VIEW)).getText();
//        assertEquals("Quick view ready", firstcard.findElement(QUICK_VIEW).getText());
//    }
//
//    @Test
//    @DisplayName("filter shows only Fitness products")
//    void categoryFilterShowsOnlyFitnessProducts() {
//
//        WebElement categoryDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(CATEGORY_FILTER));
//        new Select(categoryDropdown).selectByVisibleText("Fitness");
//        wait.until(ExpectedConditions.textToBePresentInElementLocated(RESULT_COUNT, "Showing"));
//        List<WebElement> cards = driver.findElements(PRODUCT_CARD);
//        assertFalse(cards.isEmpty(), "Fitness category should have products");
//
//        for (WebElement card : cards) {
//            String category = card.findElement(By.cssSelector(".eyebrow")).getText();
//            assertEquals("FITNESS", category, "Non-fitness product found");
//        }
//    }

}
