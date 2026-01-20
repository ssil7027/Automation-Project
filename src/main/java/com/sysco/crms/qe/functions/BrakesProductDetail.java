package com.sysco.crms.qe.functions;

import com.sysco.crms.qe.pages.BrakesHomePage;
import com.sysco.crms.qe.pages.BrakesProductDetailPage;

public class BrakesProductDetail {

    static BrakesProductDetailPage brakesProductDetailPage;

    public static void initProductDetailPage() {
        brakesProductDetailPage = new BrakesProductDetailPage(BrakesHomePage.syscoLabUI);
    }

    public static boolean isProductDetailPageDisplayed() {
        if (brakesProductDetailPage == null) {
            initProductDetailPage();
        }
        return brakesProductDetailPage.isProductDetailPageDisplayed();
    }

    public static boolean isAddButtonDisplayed() {
        if (brakesProductDetailPage == null) {
            initProductDetailPage();
        }
        return brakesProductDetailPage.isAddButtonDisplayed();
    }

    public static void addProductToCart(int quantity) {
        if (brakesProductDetailPage == null) {
            initProductDetailPage();
        }
        brakesProductDetailPage.addProductToCart(quantity);
    }
}

