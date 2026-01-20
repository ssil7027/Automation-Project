package com.sysco.crms.qe.functions;

import com.sysco.crms.qe.pages.BrakesHomePage;

public class BrakesHome {

    static BrakesHomePage brakesHomePage = new BrakesHomePage();

    public static void launchBrakesApplication() {
        BrakesHomePage.launchBrakesApplication();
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

    public static void clickCategory(String categoryName) {
        brakesHomePage.clickCategory(categoryName);
    }


    public static void quitApplication() {
        brakesHomePage.quitApplication();
    }
}

