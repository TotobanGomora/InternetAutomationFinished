package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MultipleWindowsPage {
    private WebDriver driver;
    private By clickHereLink = By.cssSelector("#content > div > a");

    public MultipleWindowsPage(WebDriver driver){
        this.driver = driver;
    }


    public NewWindowPage clickWindowLink(){
        driver.findElement(clickHereLink).click();

        /*
        * Use getWindowHandles() to switch to new tab in the navigator to validate
        * when its opened and
        * Use switchTo().window() and send to .window the number of tab (in this case
        * 1, using 0 at the beginning)
        * */

        Object[] windowHandles = driver.getWindowHandles().toArray();
        driver.switchTo().window((String) windowHandles[1]);
        return new NewWindowPage(driver);
    }

}
