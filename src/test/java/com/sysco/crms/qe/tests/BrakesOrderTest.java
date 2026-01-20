package com.sysco.crms.qe.tests;

import com.sysco.crms.qe.functions.BrakesHome;
import com.sysco.crms.qe.util.TestBase;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class BrakesOrderTest extends TestBase {

    @BeforeClass(alwaysRun = true)
    public void init(ITestContext iTestContext) {
        iTestContext.setAttribute("feature", "Regression_Day3 - PDPTest");
    }

    @Test(priority = 1, description = "Launch Chrome browser and navigate to Brakes Application URL")
    public void testLaunchBrakesApplication() {
        BrakesHome.launchBrakesApplication();

        BrakesHome.acceptCookies();

        softAssert.assertTrue(BrakesHome.isBrakesLogoDisplayed(), "Brakes logo is not displayed - Page may not have loaded correctly");
        softAssert.assertAll();
    }

    @Test(priority = 2, description = "Click on Cart icon and verify navigation", dependsOnMethods = "testLaunchBrakesApplication")
    public void testClickCartIcon() {
        softAssert.assertTrue(BrakesHome.isCartIconDisplayed(), "Cart icon is not displayed on the page");

        BrakesHome.clickCartIcon();

        softAssert.assertAll();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        BrakesHome.quitApplication();
    }
}

