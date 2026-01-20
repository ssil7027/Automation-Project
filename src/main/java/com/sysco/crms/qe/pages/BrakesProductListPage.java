package com.sysco.crms.qe.pages;

import com.syscolab.qe.core.ui.SyscoLabUI;
import org.openqa.selenium.By;

public class BrakesProductListPage {

    private SyscoLabUI syscoLabUI;

    private By productItems = By.cssSelector(".product-item, .js-productItem");

    public BrakesProductListPage(SyscoLabUI syscoLabUI) {
        this.syscoLabUI = syscoLabUI;
    }

    public boolean isProductListDisplayed() {
        try {
            syscoLabUI.waitTillElementLoaded(productItems, 10);
            return syscoLabUI.isDisplayed(productItems);
        } catch (Exception e) {
            return false;
        }
    }

    public void clickProductByItemCode(String itemCode) {
        By productByCode = By.xpath("//a[contains(@href,'/p/" + itemCode + "')]");
        syscoLabUI.waitTillElementLoaded(productByCode, 10);
        syscoLabUI.click(productByCode);
    }
}

