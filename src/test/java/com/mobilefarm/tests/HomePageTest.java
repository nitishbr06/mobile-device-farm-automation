
package com.mobilefarm.tests;

import com.mobilefarm.config.ExecutionTarget;
import com.mobilefarm.pages.HomePage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(
            dataProvider = "executionTargets",
            dataProviderClass = DeviceDataProvider.class,
            description = "Verify the sample app launches and displays Hello World"
    )
    public void verifyHomePageIsDisplayed(ExecutionTarget target) {

        HomePage homePage = new HomePage(driver.get());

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

    @Test(
            dataProvider = "executionTargets",
            dataProviderClass = DeviceDataProvider.class,
            description = "Verify FAB click displays the expected snackbar"
    )
    public void verifyFloatingActionButtonDisplaysSnackbar(ExecutionTarget target) {

        HomePage homePage = new HomePage(driver.get());

        Assert.assertTrue(
                homePage.isHelloWorldDisplayed(),
                "Home page should be displayed before clicking FAB"
        );

        homePage.tapFloatingActionButton();

        Assert.assertEquals(
                homePage.getSnackbarMessage(),
                "Replace with your own action",
                "Snackbar message should match the expected text"
        );
    }
}
