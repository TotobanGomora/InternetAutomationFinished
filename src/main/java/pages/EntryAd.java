package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class EntryAd {
    private WebDriver driver;
    private By TextOut = By.cssSelector("#content > div.example > p:nth-child(2)");
    private By TextModal = By.cssSelector("#modal > div.modal > div.modal-body > p");


    public EntryAd(WebDriver driver){
        this.driver = driver;
    }

    public void waitAd(){
        /*Use Explicit Wait to check if the element appears during the first 10 seconds
        when a WebElement appears using the visibilityOf method
        * */
        WebElement textModal = driver.findElement(TextModal);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(textModal));
    }

    public String validateMessage(){
        return driver.findElement(TextModal).getText();
    }

    public void closeModal(){
        driver.switchTo().alert().accept();
    }

    public String outOfModal(){
        return driver.findElement(TextOut).getText();
    }
}
