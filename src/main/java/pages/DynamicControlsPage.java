package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DynamicControlsPage {
    private WebDriver driver;
    private By Add_RemoveButton = By.cssSelector("#checkbox-example > button");
    private By Enable_DisableButton = By.cssSelector("#input-example > button");
    private By clickCheckBox = By.cssSelector("#checkbox > input[type=checkbox]");
    private By enterTextField = By.cssSelector("#input-example > input[type=text]");
    private By getTextField = By.cssSelector("#input-example > input[type=text]");
    private By enableMessage = By.id("message");
    private By removeMessage = By.id("message");


    public DynamicControlsPage(WebDriver driver){
        this.driver =  driver;
    }

    public void addRemoveCheckbox(){
        driver.findElement(Add_RemoveButton).click();
    }

    public void enableDisableButton(){
        driver.findElement(Enable_DisableButton).click();
    }

    public void waitForEnableText(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        /*
         * Use lambda expression "d->" to verify wait for the element that is not appearing*/
        wait.until(d ->driver.findElement(enableMessage).isDisplayed());
    }

    public String getInputText(){
        return driver.findElement(getTextField).getText();
    }

    public boolean checkInputText(){
        return driver.findElement(enterTextField).isEnabled();
    }

    public void clickCheckbox(){
        driver.findElement(clickCheckBox).click();
    }

    public Boolean checkBoxEnable(){
        return driver.findElement(clickCheckBox).isSelected();
    }

    public void enterText(){
        driver.findElement(enterTextField).sendKeys("Test");
    }

    public String getEnableTextMessage(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        /*
        * Use lambda expression "d->" to verify wait for the element that is not appearing*/
        wait.until(d ->driver.findElement(enableMessage).isDisplayed());
        return driver.findElement(enableMessage).getText();
    }


    public String getRemoveTextMessage(){
        return driver.findElement(removeMessage).getText();
    }


}
