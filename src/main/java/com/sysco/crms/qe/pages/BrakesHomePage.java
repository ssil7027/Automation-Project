package com.sysco.crms.qe.pages;

import com.sysco.crms.qe.common.Constants;
import com.syscolab.qe.core.ui.SyscoLabUI;
import com.syscolab.qe.core.ui.web.SyscoLabWUI;
import org.openqa.selenium.By;

public class BrakesHomePage {

    public static SyscoLabUI syscoLabUI;

    private By btnAcceptAllCookies = By.id("onetrust-accept-btn-handler");
    private By imgBrakesLogo = By.xpath("//header//img | //img[contains(@src,'logo')] | //*[contains(@class,'logo')]//img");
    private By iconCart = By.xpath("//*[contains(@class,'basket') or contains(@class,'cart') or contains(@class,'Cart') or contains(@class,'Basket')]/ancestor-or-self::a | //a[contains(@href,'cart') or contains(@href,'basket')] | //*[@data-testid='mini-cart'] | //button[contains(@class,'cart') or contains(@class,'basket')]");

    public static void launchBrakesApplication() {
        syscoLabUI = new SyscoLabWUI(Constants.BROWSER);
        syscoLabUI.maximizeWindow();
        syscoLabUI.navigateTo(Constants.APP_URL);
        syscoLabUI.setTimeOut(30);
    }

    public void acceptCookies() {
        System.out.println("=== ACCEPT COOKIES METHOD CALLED ===");
        syscoLabUI.sleep(5); // Wait 5 seconds for cookie popup to load
        System.out.println("Sleep completed, now clicking cookie button...");

        By cookieBtn = By.id("onetrust-accept-btn-handler");

        // Simply use syscoLabUI.click() - same pattern as LoginPage
        syscoLabUI.click(cookieBtn);
        System.out.println("=== COOKIE BUTTON CLICKED ===");

        syscoLabUI.sleep(2); // Wait 2 seconds for popup to close
    }

    public boolean isBrakesLogoDisplayed() {
        try {
            syscoLabUI.waitTillElementLoaded(imgBrakesLogo, 10);
            return syscoLabUI.isDisplayed(imgBrakesLogo);
        } catch (Exception e) {
            return false;
        }
    }

    public void clickCartIcon() {
        try {
            syscoLabUI.waitTillElementLoaded(iconCart, 15);
            syscoLabUI.click(iconCart);
            syscoLabUI.sleep(3); // Wait 3 seconds for cart page/popup to load
        } catch (Exception e) {
            System.out.println("Failed to click cart icon: " + e.getMessage());
            throw e;
        }
    }

    public boolean isCartIconDisplayed() {
        try {
            syscoLabUI.waitTillElementLoaded(iconCart, 10);
            return syscoLabUI.isDisplayed(iconCart);
        } catch (Exception e) {
            return false;
        }
    }

    public void quitApplication() {
        if (syscoLabUI != null) {
            syscoLabUI.quit();
        }
    }

    public void sleep(int seconds) {
        syscoLabUI.sleep(seconds);
    }
}

