package com.sysco.crms.qe.pages;

import com.syscolab.qe.core.ui.SyscoLabUI;
import org.openqa.selenium.By;

public class BrakesProductDetailPage {

    private SyscoLabUI syscoLabUI;

    private By quantityInput = By.cssSelector("input.quantity-update__input.js-productQtyInput");
    private By addToCartButton = By.cssSelector("button.js-addToCartBtn");

    public BrakesProductDetailPage(SyscoLabUI syscoLabUI) {
        this.syscoLabUI = syscoLabUI;
    }

    public boolean isProductDetailPageDisplayed() {
        try {
            syscoLabUI.waitTillElementLoaded(quantityInput, 10);
            return syscoLabUI.isDisplayed(quantityInput);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isAddButtonDisplayed() {
        try {
            syscoLabUI.waitTillElementLoaded(addToCartButton, 5);
            return syscoLabUI.isDisplayed(addToCartButton);
        } catch (Exception e) {
            return false;
        }
    }

    public void setQuantity(int quantity) {
        syscoLabUI.waitTillElementLoaded(quantityInput, 5);
        syscoLabUI.click(quantityInput);
        syscoLabUI.clear(quantityInput);
        syscoLabUI.sendKeys(quantityInput, String.valueOf(quantity));
    }

    public void clickAddToCart() {
        syscoLabUI.waitTillElementLoaded(addToCartButton, 5);
        syscoLabUI.click(addToCartButton);
    }

    public void addProductToCart(int quantity) {
        setQuantity(quantity);
        clickAddToCart();
    }
}

