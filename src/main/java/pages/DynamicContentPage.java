package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class DynamicContentPage {
    private WebDriver driver;
    private By text1 = By.cssSelector("#content > div:nth-child(1) > div.large-10.columns");
    private By text2 = By.cssSelector("#content > div:nth-child(4) > div.large-10.columns");
    private By text3 = By.cssSelector("#content > div:nth-child(7) > div.large-10.columns");
    private By clickHereLink = By.xpath("//*[@id=\"content\"]/div/p[2]/a");

    public DynamicContentPage(WebDriver driver){
        this.driver = driver;
    }

    public String SaveText1(){
        return driver.findElement(text1).getText();
    }

    public void ClickUpdatelink(){
        driver.findElement(clickHereLink).click();
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
    }

    public String SaveNewText(){
        return driver.findElement(text1).getText();
    }

}
