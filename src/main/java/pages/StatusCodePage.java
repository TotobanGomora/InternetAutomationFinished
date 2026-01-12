package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class StatusCodePage {

    private WebDriver driver;
    private By pageFor200 = By.cssSelector("#content>div>ul>li:nth-child(1)>a");
    private By pageFor301 = By.cssSelector("#content>div>ul>li:nth-child(2)>a");
    private By pageFor404 = By.cssSelector("#content>div>ul>li:nth-child(3)>a");
    private By pageFor500 = By.cssSelector("#content>div>ul>li:nth-child(4)>a");



    public StatusCodePage(WebDriver driver){
        this.driver = driver;
    }

    public TwoHundPage click200Page(){
        driver.findElement(pageFor200).click();
        return new TwoHundPage(driver);
    }

    public ThreeHundPage click301Page(){
        driver.findElement(pageFor301).click();
        return new ThreeHundPage(driver);
    }

    public FourHundPage click404Page(){
        driver.findElement(pageFor404).click();
        return new FourHundPage(driver);
    }

    public FiveHundPage click500page(){
        driver.findElement(pageFor500).click();
        return new FiveHundPage(driver);
    }

}
