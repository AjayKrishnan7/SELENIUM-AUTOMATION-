package pagesRenamed.componments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pagesRenamed.BasePage;
import pagesRenamed.CartPage;


public class Header extends BasePage {
    private static final By CART_ICON=By.cssSelector("[data-test='cart-icon']");

    public Header(WebDriver driver){
        super(driver);
    }

    public CartBadge cartBadge(){
        return new CartBadge(wait);

    }

    public CartPage openCart(){
        click(CART_ICON);
        return new CartPage(driver);
    }
}