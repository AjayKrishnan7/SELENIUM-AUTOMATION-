package Nykaa.nykaapages;

import Nykaa.nykaasupport.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;


public class BasePageNykaa {

    public WebDriver driver;
    public WebDriverWait wait;

    public BasePageNykaa(WebDriver driver)
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void  location()
    {
        driver.get(Config.home());
    }

    public WebElement visible(By by)
    {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    public List<WebElement> visibleall(By by)
    {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(by));
    }

    public String getText(By by)
    {
        return driver.findElement(by).getText();
    }

    public void click(By by)
    {
         wait.until(ExpectedConditions.elementToBeClickable(by)).click();
    }

    public List<WebElement> findElements(By by)
    {
       return driver.findElements(by);
    }
}
