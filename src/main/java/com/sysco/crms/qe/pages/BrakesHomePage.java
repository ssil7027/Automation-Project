package com.sysco.crms.qe.pages;

import com.sysco.crms.qe.common.Constants;
import com.syscolab.qe.core.ui.SyscoLabUI;
import com.syscolab.qe.core.ui.web.SyscoLabWUI;
import org.openqa.selenium.By;

public class BrakesHomePage {

    public static SyscoLabUI syscoLabUI;

    private By imgBrakesLogo = By.xpath("//header//img | //img[contains(@src,'logo')] | //*[contains(@class,'logo')]//img");
    private By iconCart = By.cssSelector("[data-testid='mini-cart'], .mini-cart, .cart-icon, a[href*='cart'], a[href*='basket'], [class*='basket'], [class*='trolley']");

    public static void launchBrakesApplication() {
        syscoLabUI = new SyscoLabWUI(Constants.BROWSER);
        syscoLabUI.maximizeWindow();
        syscoLabUI.navigateTo(Constants.APP_URL);
        syscoLabUI.setTimeOut(5);
    }

    public void acceptCookies() {
        By cookieBtn = By.id("onetrust-accept-btn-handler");
        try {
            syscoLabUI.waitTillElementLoaded(cookieBtn, 3);
            syscoLabUI.click(cookieBtn);
        } catch (Exception e) {
            // Cookie already dismissed or not present
        }
    }

    public boolean isBrakesLogoDisplayed() {
        try {
            syscoLabUI.waitTillElementLoaded(imgBrakesLogo, 5);
            return syscoLabUI.isDisplayed(imgBrakesLogo);
        } catch (Exception e) {
            return false;
        }
    }

    public void clickCartIcon() {
        syscoLabUI.waitTillElementLoaded(iconCart, 5);
        syscoLabUI.click(iconCart);
    }

    public boolean isCartIconDisplayed() {
        try {
            return syscoLabUI.isDisplayed(iconCart);
        } catch (Exception e) {
            return false;
        }
    }

    public void clickCategory(String categoryName) {
        By categoryLocator = By.xpath("//nav//a[contains(text(),'" + categoryName + "')] | //header//a[contains(text(),'" + categoryName + "')] | //a[contains(@class,'nav') and contains(text(),'" + categoryName + "')]");
        syscoLabUI.waitTillElementLoaded(categoryLocator, 5);
        syscoLabUI.click(categoryLocator);
    }

    public void quitApplication() {
        if (syscoLabUI != null) {
            syscoLabUI.quit();
        }
    }
}

