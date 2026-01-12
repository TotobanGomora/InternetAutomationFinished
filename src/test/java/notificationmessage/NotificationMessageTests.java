package notificationmessage;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class NotificationMessageTests extends BaseTests {

    @Test
    public void actionSuccesful(){
        var homepage = homePage.clickNotificationMessage();
        assertEquals(homepage.getNotification(),"Action successful", "Unsuccesful action" );
    }


}
