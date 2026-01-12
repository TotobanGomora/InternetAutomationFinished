package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class InputPage {
    private WebDriver driver;
    private By inputField1 = By.cssSelector("#content > div > div > div > input[type=number]");


    public InputPage(WebDriver driver){
        this.driver = driver;
    }

    public void SelectInputField(){
        driver.findElement(inputField1).click();
    }

    public void InsertNumber(int number){
        driver.findElement(inputField1).sendKeys(Keys.ARROW_UP);
    }

    /*
    * Use GetAttribute to get the value of the element inside of the DOM properties, cause it is a
    * input element, not normal element*/
    public int CheckActualNumber(){
        return Integer.valueOf(driver.findElement(inputField1).getAttribute("valueAsNumber"));
    }
}
