package pagesRenamed;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CatalogPage extends BasePage {
    private static final By SEARCH =By.cssSelector("[data-test = 'search-input']");
    private static final By PRODUCT_LINK = By.cssSelector("[data-test='product-card'] a");
    private static final By NAME= By.cssSelector("[data-test='catalog-title']");
    private static final By COUNT= By.cssSelector("[data-test='catalog-result-count']");
    private static final By EMPTY_SEARCH= By.cssSelector("[data-test='empty-search']");
    private static final By SORT_BY = By.cssSelector("[data-test='sort-select']");

    public CatalogPage(WebDriver driver) {
        super(driver);
    }


    public CatalogPage gotolocation()
    {
        location();
        return this;
    }

    public CatalogPage searchFor(String query, String expectedcount)
    {
        gotolocation();
        WebElement search = visible(SEARCH);
        search.clear();
        search.sendKeys(query);
        search.sendKeys(Keys.ENTER);
//        SearchCount(COUNT, expectedcount);
        return this;
    }

    public String Cataloggettitle(){
       return togetText(NAME);
    }


    public String cataloggetCount(){
        return togetText(COUNT);
    }

    public ProductPageRenamed catalogToProduct(){
        click(PRODUCT_LINK);
        return new ProductPageRenamed(driver);
    }

public WebElement emptySearch()
{
    return visible(EMPTY_SEARCH)  ;
}

public WebElement filter()
{
    return find(SORT_BY)  ;
}


    public CatalogPage open()
    {
       location();
        return this;
    }

    public ProductPageRenamed openFirstProduct()
    {

        findBy(PRODUCT_LINK).getFirst().click();

        return new ProductPageRenamed(driver);
    }
}
