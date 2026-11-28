package pagesRenamed.componments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pagesRenamed.CatalogPage;

import java.util.List;

public class ProductCard extends CatalogPage {

    private static final By PRODUCT_CARD= By.cssSelector("[data-test='product-card']");
    private static final By PRODUCT_TITLE= By.cssSelector("[data-test='product-title']");
    private static final By PRODUCT_PRICE= By.cssSelector("[data-test='product-price']");
    private static final By DETAIL_NAME = By.cssSelector("[data-test = 'detail-name']");

    public ProductCard(WebDriver driver) {
        super(driver);
    }

    public List<WebElement> cataloggetProductCard()
    {
        return findAll(PRODUCT_CARD);
    }

    public String cataloggetProductCardTitle()
    {
        return togetText(PRODUCT_TITLE);
    }

    public WebElement catalogproductPrice() {
        return find(PRODUCT_PRICE);
    }

    public int cataloggetProductPriceValue() {
        return cardPrice(PRODUCT_PRICE);
    }

    public WebElement catalogproductName() {
        return visible(DETAIL_NAME);
    }


}
