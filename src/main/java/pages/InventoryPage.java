package pages;

import constants.CommonConstants;
import locators.Locators;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.InteractionUtil;
import utils.LogUtil;

import java.util.ArrayList;
import java.util.List;

public class InventoryPage {

    private final WebDriver driver;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isOnInventoryPage() {
        boolean result = driver.getCurrentUrl().contains(CommonConstants.INVENTORY_URL_FRAGMENT)
                && InteractionUtil.isElementDisplayed(driver, Locators.Inventory.PAGE_TITLE);
        LogUtil.info("On inventory page: " + result);
        return result;
    }

    public String getPageTitle() {
        return InteractionUtil.getText(driver, Locators.Inventory.PAGE_TITLE);
    }

    public List<String> addMultipleProductsToCart(int count) {
        LogUtil.info("Adding " + count + " products to cart");
        List<WebElement> items = InteractionUtil.findElements(driver, Locators.Inventory.INVENTORY_ITEMS);
        List<String> addedProducts = new ArrayList<>();

        for (int i = 0; i < count && i < items.size(); i++) {
            WebElement item = items.get(i);
            String productName = item.findElement(Locators.Inventory.ITEM_NAME).getText();
            item.findElement(Locators.Inventory.ADD_TO_CART_BUTTON).click();
            addedProducts.add(productName);
            LogUtil.info("Added product to cart: " + productName);
        }

        return addedProducts;
    }

    public int getCartBadgeCount() {
        try {
            int count = Integer.parseInt(InteractionUtil.getText(driver, Locators.Inventory.CART_BADGE));
            LogUtil.info("Cart badge count: " + count);
            return count;
        } catch (Exception e) {
            LogUtil.warn("Cart badge not visible, returning 0");
            return 0;
        }
    }

    public CartPage openCart() {
        LogUtil.info("Opening cart page");
        InteractionUtil.click(driver, Locators.Inventory.CART_LINK);
        if (!InteractionUtil.waitForUrlContains(driver, CommonConstants.CART_URL_FRAGMENT, 10)) {
            throw new RuntimeException("Did not navigate to cart page");
        }
        return new CartPage(driver);
    }

    public String getProductNameByIndex(int index) {
        List<WebElement> items = InteractionUtil.findElements(driver, Locators.Inventory.INVENTORY_ITEMS);
        String name = items.get(index).findElement(Locators.Inventory.ITEM_NAME).getText();
        LogUtil.info("Product at index " + index + ": " + name);
        return name;
    }
}
