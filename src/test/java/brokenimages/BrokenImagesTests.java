package brokenimages;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class BrokenImagesTests extends BaseTests {
    @Test
    public void checkImage1(){
        var homepage = homePage.clickBrokenImages();
        assertEquals(homepage.CheckImage1(), false, "Image found");

    }

    @Test
    public void checkImage2(){
        var homepage = homePage.clickBrokenImages();
        assertEquals(homepage.CheckImage2(), false, "Image found");

    }
    @Test
    public void checkImage3(){
        var homepage = homePage.clickBrokenImages();
        assertEquals(homepage.CheckImage3(), true, "Image not found");

    }
}
