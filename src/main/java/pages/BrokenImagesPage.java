package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BrokenImagesPage {
    private WebDriver driver;
    private By image1 = By.xpath("//*[@id=\"content\"]/div/img[2]");
    private By image2 = By.cssSelector("#content > div > img:nth-child(2)");
    private By image3 = By.cssSelector("#content > div > img:nth-child(3)");

    public BrokenImagesPage(WebDriver driver){
        this.driver = driver;
    }
    public boolean CheckImage1(){
        int Height = Integer.valueOf(driver.findElement(image1).getAttribute("naturalHeight"));
        int Width = Integer.valueOf(driver.findElement(image1).getAttribute("naturalWidth"));
        if(Height >0 && Width >0){
            return true;
        }

        else{
            return false;
        }
    }

    public boolean CheckImage2(){
        int Height = Integer.valueOf(driver.findElement(image2).getAttribute("naturalHeight"));
        int Width = Integer.valueOf(driver.findElement(image2).getAttribute("naturalWidth"));
        if(Height >0 && Width >0){
            return true;
        }

        else{
            return false;
        }
    }

    public boolean CheckImage3(){
        int Height = Integer.valueOf(driver.findElement(image3).getAttribute("naturalHeight"));
        int Width = Integer.valueOf(driver.findElement(image3).getAttribute("naturalWidth"));
        if(Height >0 && Width >0){
            return true;
        }

        else{
            return false;
        }
    }
}
