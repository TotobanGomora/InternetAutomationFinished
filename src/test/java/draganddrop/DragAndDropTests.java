package draganddrop;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class DragAndDropTests extends BaseTests {
    @Test
    public void verifymoveAtoB(){
        var homepage = homePage.clickDragAndDrop();
        homepage.dragAtoB();
        assertEquals(homepage.verifyMoveElementAtoB(), 230, "Element has not moved from original place");
    }
}
