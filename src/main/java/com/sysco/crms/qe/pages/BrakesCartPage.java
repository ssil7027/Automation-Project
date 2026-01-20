package com.sysco.crms.qe.pages;

import com.syscolab.qe.core.ui.SyscoLabUI;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class BrakesCartPage {

    private SyscoLabUI syscoLabUI;

    private By cartPageTitle = By.xpath("//*[contains(@class,'cart-page') or contains(@class,'basket-page') or contains(text(),'Basket Summary') or contains(text(),'Your Cart') or contains(text(),'Shopping Basket')]");
    private By txtEmptyCartMessage = By.xpath("//*[contains(text(),\"You haven't added anything to this basket\") or contains(text(),'basket is empty') or contains(text(),'cart is empty')]");
    private By cartItemQuantityInput = By.cssSelector("input.quantity-update__input.js-productCartQtyInput");
    private By cartPlusButton = By.cssSelector("button.js-cartQtyChangeBtn[data-action='add']");
    private By deleteButton = By.cssSelector("button.cart-item__remove.js-cartItemDetailBtn");
    private By confirmDeleteButton = By.cssSelector("button#confirmZeroQuantityCart");

    // Quick Add locators
    private By quickAddProductCodeInput = By.cssSelector("input.js-quickAddProductCode");
    private By quickAddQuantityInput = By.cssSelector("input.js-quickAddQty");
    private By quickAddButton = By.cssSelector("button.js-quickAddSubmitButton");

    public BrakesCartPage(SyscoLabUI syscoLabUI) {
        this.syscoLabUI = syscoLabUI;
    }

    public boolean isCartPageDisplayed() {
        try {
            syscoLabUI.waitTillElementLoaded(cartPageTitle, 5);
            return syscoLabUI.isDisplayed(cartPageTitle);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isCartEmpty() {
        try {
            syscoLabUI.waitTillElementLoaded(txtEmptyCartMessage, 5);
            return syscoLabUI.isDisplayed(txtEmptyCartMessage);
        } catch (Exception e) {
            return false;
        }
    }

    public String getEmptyCartMessage() {
        try {
            syscoLabUI.waitTillElementLoaded(txtEmptyCartMessage, 5);
            return syscoLabUI.getText(txtEmptyCartMessage);
        } catch (Exception e) {
            return "";
        }
    }

    public int getItemQuantity() {
        try {
            syscoLabUI.waitTillElementLoaded(cartItemQuantityInput, 5);
            String value = syscoLabUI.getAttribute(cartItemQuantityInput, "value");
            return Integer.parseInt(value);
        } catch (Exception e) {
            return 0;
        }
    }

    public void clickPlusButton() {
        syscoLabUI.waitTillElementLoaded(cartPlusButton, 5);
        syscoLabUI.click(cartPlusButton);
    }

    public boolean isItemDisplayedByCode(String itemCode) {
        try {
            By itemByCode = By.xpath("//a[contains(@href,'/p/" + itemCode + "')]");
            syscoLabUI.waitTillElementLoaded(itemByCode, 5);
            return syscoLabUI.isDisplayed(itemByCode);
        } catch (Exception e) {
            return false;
        }
    }

    public void clickDeleteButton() {
        syscoLabUI.waitTillElementLoaded(deleteButton, 5);
        syscoLabUI.click(deleteButton);
    }

    public void confirmDelete() {
        try {
            syscoLabUI.waitTillElementLoaded(confirmDeleteButton, 5);
            syscoLabUI.click(confirmDeleteButton);
        } catch (Exception e) {
            // No confirmation dialog appeared
        }
    }

    public void deleteItemFromCart() {
        clickDeleteButton();
        confirmDelete();
    }

    public void quickAddItem(String productCode, int quantity) {
        syscoLabUI.waitTillElementLoaded(quickAddProductCodeInput, 5);
        syscoLabUI.click(quickAddProductCodeInput);
        syscoLabUI.clear(quickAddProductCodeInput);
        syscoLabUI.sendKeys(quickAddProductCodeInput, productCode);

        syscoLabUI.waitTillElementLoaded(quickAddQuantityInput, 5);
        WebElement qtyInput = syscoLabUI.findElement(quickAddQuantityInput);
        syscoLabUI.click(quickAddQuantityInput);

        // Use JavaScript to set value directly (There was a bug when entering a value for quantity - Always a '1' before the value)
        ((org.openqa.selenium.JavascriptExecutor) syscoLabUI.getDriver()).executeScript("arguments[0].value = '';", qtyInput);
        ((org.openqa.selenium.JavascriptExecutor) syscoLabUI.getDriver()).executeScript("arguments[0].value = arguments[1];", qtyInput, String.valueOf(quantity));
        // Trigger input event so the page recognizes the change
        ((org.openqa.selenium.JavascriptExecutor) syscoLabUI.getDriver()).executeScript("arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", qtyInput);

        syscoLabUI.waitTillElementLoaded(quickAddButton, 5);
        syscoLabUI.click(quickAddButton);
    }
}

