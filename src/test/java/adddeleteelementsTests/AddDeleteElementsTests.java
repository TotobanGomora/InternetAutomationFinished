package adddeleteelementsTests;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class AddDeleteElementsTests extends BaseTests {
    @Test
    public void TwoElements() {
        var addelements = homePage.clickAddRemoveElements();
        for (int j = 0; j < 3; j++) {
            addelements.AddElement(j);
        }
        addelements.DeleteElement();
        int Result = addelements.TotalElements();
        assertEquals(Result, 2, "Number of elements incorrect");
    }
}
