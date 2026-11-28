package Nykaa.nykaapages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage extends BasePageNykaa
{
    public static By productCard = By.cssSelector("[class='css-1eidtqq']");
    public static By productCardText = By.cssSelector("[data-at='plp-product-count']");
    public static By productCardFUll = By.cssSelector("[class='css-1ago99h']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public ProductPage productHeading()
    {
        visible(productCard);
        getText(productCardText);
        return this;
    }

    public ProductViewPage productClick()
    {
        findElements(productCardFUll).get(0).click();

// ✅ SWITCH TO NEW TAB
        for (String handle : driver.getWindowHandles()) {
            driver.switchTo().window(handle);
        }

        // ✅ NOW wait for product page
        wait.until(ExpectedConditions.urlContains("/p/"));

        return new ProductViewPage(driver);
    }



}
