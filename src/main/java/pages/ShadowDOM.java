package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ShadowDOM {
    private WebDriver driver;
    private By listText = By.cssSelector("#content > my-paragraph:nth-child(5) > ul > li:nth-child(2)");

    public  ShadowDOM(WebDriver driver){
        this.driver = driver;
    }

    public String getListText(){
        return driver.findElement(listText).getText();
    }

}
