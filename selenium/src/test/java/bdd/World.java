package bdd;

import org.openqa.selenium.WebDriver;
import pages.CartPage;
import pages.CatalogPage;
import pages.CheckoutPage;
import pages.ProductPage;
import pages.components.Header;

public class World {

    public WebDriver driver;
    public CatalogPage catalog;
    public ProductPage product;
    public CartPage cart;
    public CheckoutPage checkout;

    public Header header()
    {
        return new Header(driver);
    }

}
