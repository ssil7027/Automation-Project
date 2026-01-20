package com.sysco.crms.qe.tests;

import com.sysco.crms.qe.common.Constants;
import com.sysco.crms.qe.functions.BrakesCart;
import com.sysco.crms.qe.functions.BrakesHome;
import com.sysco.crms.qe.functions.BrakesProductDetail;
import com.sysco.crms.qe.functions.BrakesProductList;
import com.sysco.crms.qe.util.TestBase;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class E2E_Order_Placement_Test extends TestBase {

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

    @Test(priority = 3, description = "Verify cart page is displayed with empty cart message", dependsOnMethods = "testClickCartIcon")
    public void testVerifyEmptyCart() {
        softAssert.assertTrue(BrakesCart.isCartPageDisplayed(), "Cart page is not displayed");
        softAssert.assertTrue(BrakesCart.isCartEmpty(), "Empty cart message is not displayed");
        softAssert.assertEquals(BrakesCart.getEmptyCartMessage(), "You haven't added anything to this basket.", "Empty cart message text mismatch");
        softAssert.assertAll();
    }

    @Test(priority = 4, description = "Click on Disposables category", dependsOnMethods = "testVerifyEmptyCart")
    public void testClickDisposablesCategory() {
        BrakesHome.clickCategory(Constants.CATEGORY_NAME);

        softAssert.assertTrue(BrakesProductList.isProductListDisplayed(), "Product list is not displayed");
        softAssert.assertAll();
    }

    @Test(priority = 5, description = "Click on product with item code 137003", dependsOnMethods = "testClickDisposablesCategory")
    public void testClickProductByItemCode() {

        BrakesProductList.clickProductByItemCode(Constants.PRODUCT_ITEM_CODE);

        softAssert.assertTrue(BrakesProductDetail.isProductDetailPageDisplayed(), "Product detail page is not displayed");
        softAssert.assertAll();
    }

    @Test(priority = 6, description = "Verify the Add button is displayed", dependsOnMethods = "testClickProductByItemCode")
    public void testVerifyAddButtonDisplayed() {
        softAssert.assertTrue(BrakesProductDetail.isAddButtonDisplayed(), "Add button is not displayed on the product page");
        softAssert.assertAll();
    }

    @Test(priority = 7, description = "Add 3 of the product to cart", dependsOnMethods = "testVerifyAddButtonDisplayed")
    public void testAddProductToCartWithQuantity() {
        BrakesProductDetail.addProductToCart(3);

        softAssert.assertAll();
    }

    @Test(priority = 8, description = "Navigate to cart", dependsOnMethods = "testAddProductToCartWithQuantity")
    public void testNavigateToCart() {
        BrakesHome.clickCartIcon();

        softAssert.assertTrue(BrakesCart.isCartPageDisplayed(), "Cart page is not displayed");
        softAssert.assertAll();
    }

    @Test(priority = 9, description = "Verify item count and item code is correct", dependsOnMethods = "testNavigateToCart")
    public void testVerifyCartItemDetails() {
        softAssert.assertTrue(BrakesCart.isItemDisplayedByCode(Constants.PRODUCT_ITEM_CODE),
                "Product with item code " + Constants.PRODUCT_ITEM_CODE + " is not displayed in cart");
        softAssert.assertEquals(BrakesCart.getItemQuantity(), 3, "Item quantity is not 3");
        softAssert.assertAll();
    }

    @Test(priority = 10, description = "Increase the item count by 1", dependsOnMethods = "testVerifyCartItemDetails")
    public void testIncreaseItemCount() {
        BrakesCart.clickPlusButton();

        softAssert.assertAll();
    }

    @Test(priority = 11, description = "Verify new count is 4", dependsOnMethods = "testIncreaseItemCount")
    public void testVerifyNewItemCount() {
        softAssert.assertEquals(BrakesCart.getItemQuantity(), 4, "Item quantity is not 4 after increasing by 1");
        softAssert.assertAll();
    }

    @Test(priority = 12, description = "Delete item from basket", dependsOnMethods = "testVerifyNewItemCount")
    public void testDeleteItemFromBasket() {
        BrakesCart.deleteItemFromCart();

        softAssert.assertAll();
    }

    @Test(priority = 13, description = "Verify basket is empty after deletion", dependsOnMethods = "testDeleteItemFromBasket")
    public void testVerifyBasketIsEmptyAfterDeletion() {
        softAssert.assertTrue(BrakesCart.isCartEmpty(), "Basket is not empty after deleting item");
        softAssert.assertAll();
    }

    @Test(priority = 14, description = "Add same item via quick add with quantity 1", dependsOnMethods = "testVerifyBasketIsEmptyAfterDeletion")
    public void testQuickAddItem() {
        BrakesCart.quickAddItem(Constants.PRODUCT_ITEM_CODE, 1);

        softAssert.assertAll();
    }

    @Test(priority = 15, description = "Verify item is present with quantity 1", dependsOnMethods = "testQuickAddItem")
    public void testVerifyQuickAddItemDetails() {
        softAssert.assertTrue(BrakesCart.isItemDisplayedByCode(Constants.PRODUCT_ITEM_CODE),
                "Product with item code " + Constants.PRODUCT_ITEM_CODE + " is not displayed in cart after quick add");
        softAssert.assertEquals(BrakesCart.getItemQuantity(), 1, "Item quantity is not 1 after quick add");
        softAssert.assertAll();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        BrakesHome.quitApplication();
    }
}

