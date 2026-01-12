package FormyTests;

import base.BaseTests;

import exercisechap42pages.FormSubbmited;
import exercisechap42pages.formyHomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class Formytest1 extends BaseTests {
    private WebDriver driver;
    protected formyHomePage formyHomePage;

    @BeforeClass
        public void setUp(){
            System.setProperty("webdriver.chrome.driver", "resources/chromedriver");
            driver = new ChromeDriver();
            driver.get("http://formy-project.herokuapp.com/form");

            formyHomePage = new formyHomePage(driver);
            //driver.get("http://formy-project.herokuapp.com/thanks");
    }

    @AfterClass
        public void tearDown(){
            driver.quit();
    }
}
