package Nykaa.nykaasupport;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static Nykaa.nykaasupport.Config.headless;

public class DriveFactory {


    public  static WebDriver chromeDriver()
    {
        ChromeOptions options = new ChromeOptions();

        if(headless())
        {
           options.addArguments("headless=new");
        }
        options.addArguments("window-size=1400,900");

        return new ChromeDriver(options);
    }

}
