package com.sysco.crms.qe.functions;

import com.sysco.crms.qe.pages.BrakesHomePage;
import com.sysco.crms.qe.pages.BrakesProductListPage;

public class BrakesProductList {

    static BrakesProductListPage brakesProductListPage;

    public static void initProductListPage() {
        brakesProductListPage = new BrakesProductListPage(BrakesHomePage.syscoLabUI);
    }

    public static boolean isProductListDisplayed() {
        if (brakesProductListPage == null) {
            initProductListPage();
        }
        return brakesProductListPage.isProductListDisplayed();
    }

    public static void clickProductByItemCode(String itemCode) {
        if (brakesProductListPage == null) {
            initProductListPage();
        }
        brakesProductListPage.clickProductByItemCode(itemCode);
    }
}

