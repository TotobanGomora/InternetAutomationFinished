package exitintent;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class ExitIntentTests extends BaseTests {
    @Test
    public void createModal(){
        var homepage = homePage.clickExitIntent();
        homepage.openModal();
        String text= homepage.getTextModal();
        assertEquals(text, "It's commonly used to encourage a user to take an action (e.g., give their e-mail address to sign up for something).", "Not modal found");
    }
}
