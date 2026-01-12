package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class AddRemoveElementsPage {
    private WebDriver driver;
    private By AddButton = By.cssSelector("#content > div > button");
    private By DeleteButton = By.cssSelector("#elements > button:nth-child(1)");

    public AddRemoveElementsPage(WebDriver driver){
        this.driver = driver;
    }

    public void AddElement(int j){
        driver.findElement(AddButton).click();
    }

    public void DeleteElement(){
        driver.findElement(DeleteButton).click();
    }

    public int TotalElements(){
        List<WebElement> Elements = driver.findElements(By.className("added-manually"));
        return Elements.size();
    }
}
