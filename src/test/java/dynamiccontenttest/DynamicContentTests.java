package dynamiccontenttest;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class DynamicContentTests extends BaseTests {
    @Test
    public void CompareText1(){
        var homepage = homePage.clickDynamicContent();
        String Text_1 = homepage.SaveText1();
        homepage.ClickUpdatelink();
        String Text_2 =homepage.SaveNewText();
        assertEquals(Text_1, Text_2, "Texts are different");

    }
}
