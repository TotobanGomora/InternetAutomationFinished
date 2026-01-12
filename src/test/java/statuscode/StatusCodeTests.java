package statuscode;

import base.BaseTests;
import org.testng.annotations.Test;
import pages.FiveHundPage;
import pages.FourHundPage;
import pages.ThreeHundPage;
import pages.TwoHundPage;

import static org.testng.Assert.assertEquals;


public class StatusCodeTests extends BaseTests {
    @Test
    public void TwoHundResponse() {
        var homepage = homePage.clickStatusCode();
        TwoHundPage twoHundPage = homepage.click200Page();
        int result = twoHundPage.TwoHundStatus();
        assertEquals(result, 200, "Incorrect status code");
    }

   @Test
   public void ThreeHundResponse(){
        var homepage = homePage.clickStatusCode();
       ThreeHundPage threeHundPage = homepage.click301Page();
       int result1 = threeHundPage.ThreeHundStatus();
       assertEquals(result1, 301, "Incorrect status code");
   }

    @Test
    public void FourHundResponse(){
        var homepage = homePage.clickStatusCode();
        FourHundPage fourHundPage = homepage.click404Page();
        int result2 = fourHundPage.FourHundStatus();
        assertEquals(result2, 404, "Incorrect status code");
    }


    @Test
    public void FiveHundResponse(){
        var homepage = homePage.clickStatusCode();
        FiveHundPage fiveHundPage = homepage.click500page();
        int result3 = fiveHundPage.FiveHundStatus();
        assertEquals(result3, 500, "Incorrect status code");
    }
}
