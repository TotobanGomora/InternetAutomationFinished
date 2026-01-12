package exercisechap42pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FormSubbmited {
    private WebDriver driver;

    public FormSubbmited(WebDriver driver) {
        this.driver = driver;
    }

    public String getLabelText(){
        return driver.findElement(By.cssSelector("body > div.container > h1")).getText();
    }
}
