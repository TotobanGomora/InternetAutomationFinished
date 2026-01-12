package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class HorizontalSlider {
    private WebDriver driver;
    private By Slider = By.cssSelector("#content > div > div > input[type = range] ");

    public HorizontalSlider(WebDriver driver) {
        this.driver = driver;
    }

    public void selectSlider(){
        driver.findElement(Slider).click();
    }

    public void moveSlicer(int i){
        driver.findElement(Slider).sendKeys(Keys.ARROW_RIGHT);
    }

    public String SliceResult(){
        return driver.findElement(By.id("range")).getText();
    }
}
