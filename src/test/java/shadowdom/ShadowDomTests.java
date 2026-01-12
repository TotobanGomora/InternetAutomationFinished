package shadowdom;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class ShadowDomTests extends BaseTests {
    @Test
    public void verifyText(){
        var homepage = homePage.clickShadowDom();
        assertEquals(homepage.getListText(), "In a list!", "Different messages");
    }
}
