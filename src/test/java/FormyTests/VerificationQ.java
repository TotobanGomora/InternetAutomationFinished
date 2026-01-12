package FormyTests;
import exercisechap42pages.*;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class VerificationQ extends Formytest1 {
    @Test
    public void SubmitComplete(){

        formyHomePage.setfirstName("John");
        formyHomePage.setlastName("Doe");
        formyHomePage.setjobTitle("My Job");
        formyHomePage.sethlevelEd();
        formyHomePage.setSex();
        formyHomePage.setYearsMenu();
        formyHomePage.setDate("12/12/2001");
        FormSubbmited formSubbmited = formyHomePage.clickSubmitButton();
        assertEquals(formSubbmited.getLabelText().contains("Thanks for submitting your form"), "Alert is incorrect");

    }
}
