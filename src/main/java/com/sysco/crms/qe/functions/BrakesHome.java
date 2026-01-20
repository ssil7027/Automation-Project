package com.sysco.crms.qe.functions;

import com.sysco.crms.qe.pages.BrakesHomePage;

public class BrakesHome {

    static BrakesHomePage brakesHomePage = new BrakesHomePage();

    public static void launchBrakesApplication() {
        BrakesHomePage.launchBrakesApplication();
        brakesHomePage.sleep(2); // Wait 2 seconds for page to load
    }

    public static void acceptCookies() {
        brakesHomePage.acceptCookies();
    }

    public static boolean isBrakesLogoDisplayed() {
        return brakesHomePage.isBrakesLogoDisplayed();
    }

    public static boolean isCartIconDisplayed() {
        return brakesHomePage.isCartIconDisplayed();
    }

    public static void clickCartIcon() {
        brakesHomePage.clickCartIcon();
    }

    public static void quitApplication() {
        brakesHomePage.quitApplication();
    }
}

