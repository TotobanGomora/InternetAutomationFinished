package digestauth;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class DigestTests extends BaseTests {
    @Test
    public void LoginSuccessful() {

        var homepage = homePage.clickDigestAuth();
        homepage.triggerAlert();
        String confirmation = homepage.getConfirmation();
         assertEquals(confirmation,"Congratulations! You must have the proper credentials.",
                 "Login not realized" );
     }

}


