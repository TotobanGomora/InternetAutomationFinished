package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class ExitIntentPage {
    private WebDriver driver;

    public ExitIntentPage(WebDriver driver){
        this.driver = driver;
    }

    public void openModal(){
        Actions actions = new Actions(driver);
        
        actions.moveByOffset(-10,-10).perform();
    }

    public String getTextModal(){
        Alert alert = driver.switchTo().alert();
        return driver.switchTo().alert().getText();

    }

    public void closeModal(){
        driver.switchTo().alert().accept();
    }

}
