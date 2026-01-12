package inputs;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class InputTests extends BaseTests {

    @Test
    public void VerifyThree(){
        var homepage = homePage.clickInputs();
        homepage.SelectInputField();

        for(int i=0;i<3;i++){
            homepage.InsertNumber(i);
        }
        assertEquals(homepage.CheckActualNumber(),3, "Different inputs");
    }

}
