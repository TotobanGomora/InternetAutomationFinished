package dynamiccontrols;

import base.BaseTests;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class DynamicControlTests extends BaseTests {
    @Test
    public void verifyCheckboxMarked(){
        var homepage = homePage.clickDynamicControls();
        homepage.clickCheckbox();
        assertEquals(homepage.checkBoxEnable(), true, "Checkbox is not selected");
    }

    @Test
    public void removeCheckbox(){
        var homepage = homePage.clickDynamicControls();
        homepage.addRemoveCheckbox();
        assertEquals(homepage.getEnableTextMessage(), "It's gone!", "Different messages");
    }

    @Test
    public void verifyDisableTextInput(){
        var homepage = homePage.clickDynamicControls();
        assertEquals(homepage.checkInputText(), false, "Input Text is enabled");
    }

    @Test
    public void enterText(){
        var homepage = homePage.clickDynamicControls();
        homepage.enableDisableButton();
        homepage.waitForEnableText();
        homepage.enterText();
        assertEquals(homepage.getInputText(), "Test", "Inputs are different");
    }

    /*
    * Creation test
    * Enable TextInput
    * Enter TextInput while enable
    * Enter TextInput while disable
    * */
}
