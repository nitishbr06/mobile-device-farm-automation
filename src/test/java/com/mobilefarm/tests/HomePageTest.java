
package com.mobilefarm.tests;

import com.mobilefarm.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(description = "Verify the sample app launches and displays Hello World")
    public void verifyHomePageIsDisplayed() {

        HomePage homePage = new HomePage(driver);


        Assert.assertTrue(
                homePage.isHelloWorldDisplayed(),
                "Hello World text should be displayed"
        );

        Assert.assertEquals(
                homePage.getHelloWorldText(),
                "Hello World!",
                "Displayed text should match expected value"
        );

        Assert.assertTrue(
                homePage.isToolbarDisplayed(),
                "App toolbar should be displayed"
        );
    }
}
