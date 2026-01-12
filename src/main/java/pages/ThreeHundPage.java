package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.http.HttpResponse;


public class ThreeHundPage {
    private WebDriver driver;
    private HttpResponse response;


    public ThreeHundPage(WebDriver driver){
        this.driver = driver;
    }


    /*
     * Initiate a new variable using "new" command to access to Http methods to
     * avoid errors at final execution*/
    public int ThreeHundStatus(){
        response = new HttpResponse();
        return response.getStatus();


    }
}
