package pages;

import constants.CommonConstants;
import locators.Locators;
import org.openqa.selenium.WebDriver;
import utils.InteractionUtil;
import utils.LogUtil;

public class LoginPage {

    private final WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage open() {
        LogUtil.info("Opening SauceDemo login page");
        driver.get(CommonConstants.SAUCE_DEMO_URL);
        InteractionUtil.findVisibleElement(driver, Locators.Login.LOGIN_BUTTON);
        LogUtil.info("Login page loaded successfully");
        return this;
    }

    public LoginPage enterUsername(String username) {
        LogUtil.info("Entering username: " + username);
        InteractionUtil.sendText(driver, Locators.Login.USERNAME_FIELD, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        LogUtil.info("Entering password: ****");
        InteractionUtil.sendText(driver, Locators.Login.PASSWORD_FIELD, password);
        return this;
    }

    public InventoryPage clickLogin() {
        LogUtil.info("Clicking Login button");
        InteractionUtil.click(driver, Locators.Login.LOGIN_BUTTON);
        return new InventoryPage(driver);
    }

    public InventoryPage loginAs(String username, String password) {
        LogUtil.info("Logging in as: " + username);
        enterUsername(username);
        enterPassword(password);
        return clickLogin();
    }

    public String getErrorMessage() {
        String error = InteractionUtil.getText(driver, Locators.Login.ERROR_MESSAGE);
        LogUtil.error("Login error message: " + error);
        return error;
    }
}
