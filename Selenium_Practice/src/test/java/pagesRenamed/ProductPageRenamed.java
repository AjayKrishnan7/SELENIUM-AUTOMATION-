package pagesRenamed;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;



public class ProductPageRenamed extends BasePage{

    private static final By ADD=By.cssSelector("[data-test='add-to-cart']");
    private static final By ADD_TITLE=By.cssSelector("[data-test='detail-name']");

    public ProductPageRenamed(WebDriver driver) {
        super(driver);
    }


    public String addToCartTitle(){
       return togetText(ADD_TITLE);

    }

    public CartPage addToCart(){
        click(ADD);
        return new CartPage(driver);
    }

}
