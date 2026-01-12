package entryad;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class EntryAdTests extends BaseTests {

    @Test
    public void verifyModal(){
        var homepage = homePage.clickEntryAd();
        homepage.waitAd();
        String ModalMessage = homepage.validateMessage();
        assertEquals(ModalMessage, "It's commonly used to encourage a user to take an action (e.g., give their e-mail address to sign up for something or disable their ad blocker).",
                "Different messages found");
    }
}
