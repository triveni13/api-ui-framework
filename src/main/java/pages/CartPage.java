package pages;

import constants.CommonConstants;
import locators.Locators;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.InteractionUtil;
import utils.LogUtil;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage {

    private final WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isOnCartPage() {
        boolean result = driver.getCurrentUrl().contains(CommonConstants.CART_URL_FRAGMENT)
                && InteractionUtil.isElementDisplayed(driver, Locators.Cart.PAGE_TITLE);
        LogUtil.info("On cart page: " + result);
        return result;
    }

    public int getCartItemCount() {
        int count = InteractionUtil.findAllElementsNow(driver, Locators.Cart.CART_ITEMS).size();
        LogUtil.info("Cart item count: " + count);
        return count;
    }

    public List<String> getCartItemNames() {
        List<WebElement> items = InteractionUtil.findAllElementsNow(driver, Locators.Cart.CART_ITEM_NAMES);
        List<String> names = items.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
        LogUtil.info("Cart items: " + names);
        return names;
    }

    public boolean containsProduct(String productName) {
        boolean found = getCartItemNames().contains(productName);
        LogUtil.info("Cart contains '" + productName + "': " + found);
        return found;
    }

    public CheckoutPage clickCheckout() {
        LogUtil.info("Clicking Checkout button");
        InteractionUtil.click(driver, Locators.Cart.CHECKOUT_BUTTON);
        return new CheckoutPage(driver);
    }
}
