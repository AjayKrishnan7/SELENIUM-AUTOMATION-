package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    //    private static final By CART_LINES = By.cssSelector("[data-test='cart-item']");
    private static final By CART_LINES = By.cssSelector(".cart-items");
    //    private static final By CHECKOUT_BTN = By.xpath("//button[contains(text(),'Proceed to checkout.feature')]");
//    private static final By CART_COUNT = By.cssSelector("[data-test='cart-count']");
    private static final By PROCEED = By.cssSelector("button.button.primary");

    public CartPage(WebDriver driver){
        super(driver);
    }

    public int lineCount(){
        return visibleElements(CART_LINES).size();
    }

    public CheckoutPage proceed(){
        click(PROCEED);
        return new CheckoutPage(driver);
    }
}
