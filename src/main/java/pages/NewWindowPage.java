package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NewWindowPage {
    private WebDriver driver;
    private By ConfirmationText = By.xpath("/html/body/div/h3");

    public NewWindowPage(WebDriver driver){
        this.driver = driver;
    }

    public String getNewWindowConfirm(){
        return driver.findElement(ConfirmationText).getText();
    }
}
