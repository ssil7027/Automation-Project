package com.sysco.crms.qe.functions;

import com.sysco.crms.qe.pages.BrakesCartPage;
import com.sysco.crms.qe.pages.BrakesHomePage;

public class BrakesCart {

    static BrakesCartPage brakesCartPage;

    public static void initCartPage() {
        brakesCartPage = new BrakesCartPage(BrakesHomePage.syscoLabUI);
    }

    public static boolean isCartPageDisplayed() {
        if (brakesCartPage == null) {
            initCartPage();
        }
        return brakesCartPage.isCartPageDisplayed();
    }

    public static boolean isCartEmpty() {
        if (brakesCartPage == null) {
            initCartPage();
        }
        return brakesCartPage.isCartEmpty();
    }

    public static String getEmptyCartMessage() {
        if (brakesCartPage == null) {
            initCartPage();
        }
        return brakesCartPage.getEmptyCartMessage();
    }

    public static int getItemQuantity() {
        if (brakesCartPage == null) {
            initCartPage();
        }
        return brakesCartPage.getItemQuantity();
    }

    public static void clickPlusButton() {
        if (brakesCartPage == null) {
            initCartPage();
        }
        brakesCartPage.clickPlusButton();
    }

    public static boolean isItemDisplayedByCode(String itemCode) {
        if (brakesCartPage == null) {
            initCartPage();
        }
        return brakesCartPage.isItemDisplayedByCode(itemCode);
    }

    public static void deleteItemFromCart() {
        if (brakesCartPage == null) {
            initCartPage();
        }
        brakesCartPage.deleteItemFromCart();
    }

    public static void quickAddItem(String productCode, int quantity) {
        if (brakesCartPage == null) {
            initCartPage();
        }
        brakesCartPage.quickAddItem(productCode, quantity);
    }
}

