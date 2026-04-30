package pages;

import locators.Locators;
import org.openqa.selenium.WebDriver;
import utils.InteractionUtil;
import utils.LogUtil;

public class CheckoutPage {

    private final WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public CheckoutPage enterFirstName(String firstName) {
        LogUtil.info("Entering first name: " + firstName);
        InteractionUtil.sendText(driver, Locators.Checkout.FIRST_NAME_FIELD, firstName);
        return this;
    }

    public CheckoutPage enterLastName(String lastName) {
        LogUtil.info("Entering last name: " + lastName);
        InteractionUtil.sendText(driver, Locators.Checkout.LAST_NAME_FIELD, lastName);
        return this;
    }

    public CheckoutPage enterZipCode(String zipCode) {
        LogUtil.info("Entering zip code: " + zipCode);
        InteractionUtil.sendText(driver, Locators.Checkout.ZIP_CODE_FIELD, zipCode);
        return this;
    }

    public CheckoutPage fillShippingInfo(String firstName, String lastName, String zipCode) {
        LogUtil.info("Filling shipping info");
        enterFirstName(firstName);
        enterLastName(lastName);
        enterZipCode(zipCode);
        return this;
    }

    public CheckoutPage clickContinue() {
        LogUtil.info("Clicking Continue button");
        InteractionUtil.click(driver, Locators.Checkout.CONTINUE_BUTTON);
        return this;
    }

    public CheckoutPage clickFinish() {
        LogUtil.info("Clicking Finish button");
        InteractionUtil.click(driver, Locators.Checkout.FINISH_BUTTON);
        return this;
    }

    public String getCompleteHeader() {
        return InteractionUtil.getText(driver, Locators.Checkout.COMPLETE_HEADER);
    }

    public boolean isOrderComplete() {
        boolean result = InteractionUtil.isElementDisplayed(driver, Locators.Checkout.COMPLETE_HEADER);
        LogUtil.info("Order complete: " + result);
        return result;
    }

    public String getPageTitle() {
        return InteractionUtil.getText(driver, Locators.Checkout.PAGE_TITLE);
    }

    public CheckoutPage completeOrder(String firstName, String lastName, String zipCode) {
        LogUtil.info("Completing order");
        fillShippingInfo(firstName, lastName, zipCode);
        clickContinue();
        clickFinish();
        return this;
    }
}
