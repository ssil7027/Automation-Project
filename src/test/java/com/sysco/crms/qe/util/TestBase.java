package com.sysco.crms.qe.util;

import com.sysco.crms.qe.common.Constants;
import com.syscolab.qe.core.playwright.ui.BaseBrowser;
import com.syscolab.qe.core.reporting.SyscoLabListener;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;

@Listeners(SyscoLabListener.class)
public class TestBase extends BaseBrowser {

    protected SoftAssert softAssert = new SoftAssert();

    @BeforeSuite(alwaysRun = true)
    public void configureReporting() {
        if (Constants.UPDATE_DASHBOARD) {
            System.setProperty("update.dashboard", String.valueOf(Constants.UPDATE_DASHBOARD));
            System.setProperty("daily.weekly.build", String.valueOf(Constants.QLYTICS_DAILY_WEEKLY_BUILD));
            System.setProperty("build.completion", String.valueOf(Constants.QLYTICS_BUILD_COMPLETION));
            System.setProperty("test.layers", String.valueOf(Constants.TEST_LAYER));
            System.setProperty("test.project", String.valueOf(Constants.TEST_PROJECT));
            System.setProperty("test.env", String.valueOf(Constants.TEST_ENV));
            System.setProperty("test.release", String.valueOf(Constants.TEST_RELEASE));
        }
        if (Constants.UPDATE_QMETRY) {
            System.setProperty("update.qmetry", String.valueOf(Constants.UPDATE_QMETRY));
            System.setProperty("qmetry.project.name", Constants.QMETRY_PROJECT_NAME);
            System.setProperty("qmetry.test.cycle.key", Constants.QMETRY_TEST_CYCLE_KEY);
            System.setProperty("qmetry.token", Constants.SYSCO_QMETRY_TOKEN);
            System.setProperty("qmetry.default.cycle.name", Constants.QMETRY_DEFAULT_CYCLE_NAME);
            System.setProperty("qmetry.dynamic.cycle", Constants.QMETRY_DYNAMIC_CYCLE);
            System.setProperty("qmetry.custom.fields.map", Constants.QMETRY_CUSTOM_FIELD_MAP);
        }
    }
}