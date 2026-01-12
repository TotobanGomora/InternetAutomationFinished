package alerts;


import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class ContextMenuTests extends BaseTests {

    @Test
    public void GetModalText(){
        var contextMenu = homePage.clickContextMenu();
        contextMenu.rightclickBox();
        String validation = contextMenu.getPopUpText();
        contextMenu.acceptPopUp();
        assertEquals(validation, "You selected a context menu", "Alert is incorrect");
    }

}
