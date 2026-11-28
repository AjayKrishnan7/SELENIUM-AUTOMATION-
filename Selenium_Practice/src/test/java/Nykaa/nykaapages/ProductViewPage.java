package Nykaa.nykaapages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class ProductViewPage extends BasePageNykaa{

    public static By cardHeading = By.cssSelector("[class='css-pxj4mu']");
    public static By cardPrice = By.cssSelector("[class='css-1byl9fj']");
    public static By addToCart = By.cssSelector("[data-at='add-to-bag']");
    public static By productButton = By.cssSelector("[data-at='cart-btn']");
    public static By cardQty = By.cssSelector("span.css-f942gs");
    public static By cartHeading = By.cssSelector("[data-at='brand-name']");
    public static By cardQty1 = By.cssSelector("span.css-f942gs");

//    By.xpath("//span(@class='css-f942gs')");


    public ProductViewPage(WebDriver driver)
    {
        super(driver);
    }

    public ProductViewPage cardHeading()
    {
        visible(cardHeading);
        visible(cardPrice);
        return this;
    }

    public void addTocart()
    {
        click(addToCart);
    }

    public void productButton()
    {
        click(productButton);
    }

    public String qty()
    {
        // ✅ NOW wait for product page
        wait.until(ExpectedConditions.urlContains("showCart"));

         System.out.println(findElements(cardQty));
         return null;

    }

    public ProductViewPage cartHeading()
    {
        wait.until(ExpectedConditions.urlContains("/p/"));
        visibleall(cartHeading).getFirst();
        return this;
    }


}
