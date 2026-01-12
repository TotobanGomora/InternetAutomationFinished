package typos;

import base.BaseTests;
import org.openqa.selenium.Alert;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class TyposTests extends BaseTests {
    @Test
    public void validateTypoAppears() {
        var homepage = homePage.clickTypos();
        while (homepage.actualMessage().equals(homepage.validationMessage())) {
            homepage.refreshPage();
        }
        assertEquals(homepage.actualMessage(), "Sometimes you'll see a typo, other times you won,t.", "No actual changes or typos");
        System.out.println("Total number of refreshed pages: " + homepage.totalNumberRefreshed());
    }

}
