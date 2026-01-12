package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FloatingMenu {
    private WebDriver driver;
    private By Home = By.xpath("//*[@id=\"menu\"]/ul/li[1]/a");
    private By News = By.xpath("//*[@id=\"menu\"]/ul/li[2]/a");
    private By Contact = By.xpath("//*[@id=\"menu\"]/ul/li[3]/a");
    private By About = By.xpath("//*[@id=\"menu\"]/ul/li[4]/a");


    public FloatingMenu(WebDriver driver){
        this.driver =  driver;
    }

    public String homeProperties(){
        return driver.findElement(Home).getAttribute("text");
    }

    public String newsProperties(){
        return driver.findElement(News).getAttribute("text");
    }


    public String contactProperties(){
        return driver.findElement(Contact).getAttribute("text");
    }


    public String aboutProperties(){
        return driver.findElement(About).getAttribute("text");
    }

}
