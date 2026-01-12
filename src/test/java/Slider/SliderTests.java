package Slider;

import base.BaseTests;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class SliderTests extends BaseTests{
    @Test

    public void Slidefor4(){
        var homepage = homePage.clickHorizontalSlider();
        homepage.selectSlider();
        for(int i=0; i<3; i++){
            homepage.moveSlicer(i);
        }
        assertEquals(homepage.SliceResult(), "4");
    }

}
