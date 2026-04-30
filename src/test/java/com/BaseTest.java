package com;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestContext;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import utils.LogUtil;

public abstract class BaseTest {

    protected static  final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    protected WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    @BeforeTest(alwaysRun = true)
    public void setUp(ITestContext context) {
        LogUtil.info("========== Starting <test>: " + context.getName() + " ==========");
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        WebDriver driver = new ChromeDriver(options);
        driverThreadLocal.set(driver);
        LogUtil.info("Browser launched successfully");
    }

    @AfterTest(alwaysRun = true)
    public void tearDown(ITestContext context) {
        WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove();
            LogUtil.info("Browser closed");
        }
        LogUtil.info("========== Finished <test>: " + context.getName() + " ==========");
    }
}

