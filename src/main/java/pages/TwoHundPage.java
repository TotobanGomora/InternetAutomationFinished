package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.http.HttpResponse;

public class TwoHundPage {
    private WebDriver driver;
    public HttpResponse response;

    public TwoHundPage(WebDriver driver){
        this.driver = driver;
    }

    /*
    * Initiate a new variable using "new" command to access to Http methods to
    * avoid errors at final execution*/
    public int TwoHundStatus(){
        response = new HttpResponse();
        int res = response.getStatus();
        return res;
    }
}
