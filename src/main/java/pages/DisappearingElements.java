package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DisappearingElements {
    private WebDriver driver;
    private By Gallery = By.cssSelector("#content > div > ul > li:nth-child(5) > a");

    public DisappearingElements(WebDriver driver){
        this.driver = driver;
    }

    public void refreshPage(){
        driver.navigate().refresh();
    }

    public Boolean verifyAllElements(){
        return driver.findElement(Gallery).isEnabled();
        }


    //public int numberOfAttemps()


}
