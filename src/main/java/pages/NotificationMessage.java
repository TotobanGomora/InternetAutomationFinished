package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NotificationMessage {
    private WebDriver driver;
    private By NotificationText = By.id("flash-message");

    public NotificationMessage(WebDriver driver){
        this.driver = driver;
    }

    public String getNotification(){
        return driver.findElement(NotificationText).getText();
    }


}
