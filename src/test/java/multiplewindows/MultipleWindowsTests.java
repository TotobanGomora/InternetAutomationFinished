package multiplewindows;

import base.BaseTests;
import org.testng.annotations.Test;
import pages.NewWindowPage;

import static org.testng.Assert.assertEquals;

public class MultipleWindowsTests extends BaseTests {
    @Test
    public void VerifyNewWindow(){
        var homepage = homePage.clickMultipleWindows();
        NewWindowPage newpage = homepage.clickWindowLink();
        assertEquals(newpage.getNewWindowConfirm(), "New Window", "New window not detected");
    }
}
