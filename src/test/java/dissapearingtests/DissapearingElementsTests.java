package dissapearingtests;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class DissapearingElementsTests extends BaseTests {
    @Test
    public void elementschanged(){
        var homepage = homePage.clickDisappearingElements();
            if(homepage.verifyAllElements()==true){
                assertEquals(homepage.verifyAllElements(), true, "E");
            } else {
                homepage.refreshPage();
            }
        }
}
