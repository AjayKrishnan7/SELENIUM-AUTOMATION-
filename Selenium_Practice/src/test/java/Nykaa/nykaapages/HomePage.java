package Nykaa.nykaapages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePageNykaa {

    public static By homeTitle = By.cssSelector("img[alt='Nykaa Fashion']");
    public static By searchBar = By.cssSelector("[data-at='search-input']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void gotoHome()
    {
        location();

    }

    public HomePage HomeTitle()
    {
        visible(homeTitle);
        return this;
    }


    public HomePage SearchBar(String query)
    {
        WebElement search = visible(searchBar);
        search.clear();
        search.sendKeys(query);
        search.sendKeys(Keys.ENTER);
        return this;
    }




}
