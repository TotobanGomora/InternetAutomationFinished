package floatingmenu;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class FloatingMenuTests extends BaseTests {
    @Test
    public void checkingHomeButton(){
        var homepage = homePage.clickFloatingMenu();
        assertEquals(homepage.homeProperties(), "Home", "Home option is not in the floating menu");
    }

    @Test
    public void checkingNewsButton(){
        var homepage = homePage.clickFloatingMenu();
        assertEquals(homepage.newsProperties(), "News", "Home option is not in the floating menu");
    }

    @Test
    public void checkingContactButton(){
        var homepage = homePage.clickFloatingMenu();
        assertEquals(homepage.contactProperties(), "Contact", "Home option is not in the floating menu");
    }

    @Test
    public void checkingAboutButton(){
        var homepage = homePage.clickFloatingMenu();
        assertEquals(homepage.aboutProperties(), "About", "Home option is not in the floating menu");
    }
}
