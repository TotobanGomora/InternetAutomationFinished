package pages;

import org.openqa.selenium.*;


public class DigestAuth {
    private WebDriver driver;
    private String Username = "admin";
    private String Password = "admin";
    private String domain = "the-internet.herokuapp.com/basic_auth";



    public DigestAuth(WebDriver driver){
        this.driver = driver;
    }

    public void triggerAlert() {
        /*
        * Use the header of the url like this example to access when alert is not working
        * */
        String url = "https://" + Username + ":" + Password + "@" + domain;
        driver.get(url);
    }

    public String getConfirmation(){
        return driver.findElement(By.cssSelector("div.example p")).getText().trim();
    }


}
