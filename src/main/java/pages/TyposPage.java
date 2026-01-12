package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TyposPage {
    private WebDriver driver;
    private String message = "Sometimes you'll see a typo, other times you won't.";
    private int count = 0;
    private By actualMessageElement = By.cssSelector("#content > div > p:nth-child(3)");


    public TyposPage(WebDriver driver){
        this.driver = driver;
    }

    public void refreshPage(){
        WebDriver.Navigation navigate = driver.navigate();
        navigate.refresh();
        count++;
    }

    public String validationMessage(){
        return message;
    }

    public int totalNumberRefreshed(){
        return count;
    }

    public String actualMessage(){
        return driver.findElement(actualMessageElement).getText();
    }


}
