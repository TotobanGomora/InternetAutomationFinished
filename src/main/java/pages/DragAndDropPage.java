package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropPage {
    private WebDriver driver;
    private By AElement = By.xpath("//*[@id=\"column-a\"]");
    private By BElement = By.xpath("//*[@id=\"column-b\"]");


    public DragAndDropPage(WebDriver driver){
        this.driver = driver;
    }

    public void dragAtoB(){
        WebElement sourceElement = driver.findElement(AElement);
        WebElement targetElement = driver.findElement(BElement);

        Actions actions = new Actions(driver);
        actions.dragAndDrop(sourceElement, targetElement).perform();
    }

    public int verifyMoveElementAtoB(){
        //Use elementB cause its the site when test will be doing the perform to validate
        return Integer.parseInt(driver.findElement(BElement).getAttribute("offsetLeft"));
    }
}
