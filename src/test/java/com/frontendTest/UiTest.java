package com.frontendTest;

import com.BaseTest;
import constants.CommonConstants;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;
import utils.LogUtil;

import java.util.List;

public class UiTest extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod()
    public void preRequisite() {
        loginPage = new LoginPage(getDriver());
        loginPage.open();
    }

    @Test(description = "Verify successful login with valid credentials")
    public void testValidLogin() {
        InventoryPage inventoryPage = loginPage.loginAs(CommonConstants.VALID_USERNAME, CommonConstants.VALID_PASSWORD);

        Assert.assertTrue(inventoryPage.isOnInventoryPage(), "User should land on the inventory page after login");
        Assert.assertEquals(inventoryPage.getPageTitle(), CommonConstants.PRODUCTS_PAGE_TITLE, "Page title should be 'Products'");
        LogUtil.info("Valid login test passed");
    }

    @Test(description = "Verify login fails with invalid credentials")
    public void testInvalidLogin() {
        loginPage.enterUsername("invalid_user");
        loginPage.enterPassword("wrong_password");
        loginPage.clickLogin();

        String errorMsg = loginPage.getErrorMessage();
        Assert.assertTrue(errorMsg.contains(CommonConstants.INVALID_CREDENTIALS_ERROR), "Error message should indicate invalid credentials");
        LogUtil.info("Invalid login test passed - error displayed as expected");
    }

    @Test(description = "Verify adding 2 products to cart and verifying them in cart")
    public void testAddTwoProductsToCart() {
        InventoryPage inventoryPage = loginPage.loginAs(CommonConstants.VALID_USERNAME, CommonConstants.VALID_PASSWORD);

        List<String> addedProducts = inventoryPage.addMultipleProductsToCart(2);

        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 2, "Cart badge should show 2 items");

        CartPage cartPage = inventoryPage.openCart();

        Assert.assertTrue(cartPage.isOnCartPage(), "User should be on the cart page");
        Assert.assertEquals(cartPage.getCartItemCount(), 2, "Cart should contain exactly 2 items");

        for (String productName : addedProducts) {
            Assert.assertTrue(cartPage.containsProduct(productName), "Cart should contain product: " + productName);
        }
        LogUtil.info("Add to cart test passed - 2 products verified in cart");
    }

    @Test(description = "Verify complete checkout flow with order confirmation")
    public void testCheckoutFlow() {
        InventoryPage inventoryPage = loginPage.loginAs(CommonConstants.VALID_USERNAME, CommonConstants.VALID_PASSWORD);
        inventoryPage.addMultipleProductsToCart(2);

        CheckoutPage checkoutPage = inventoryPage.openCart().clickCheckout();

        checkoutPage.completeOrder(CommonConstants.CHECKOUT_FIRST_NAME, CommonConstants.CHECKOUT_LAST_NAME, CommonConstants.CHECKOUT_ZIP_CODE);

        Assert.assertTrue(checkoutPage.isOrderComplete(), "Order should be completed successfully");
        Assert.assertEquals(checkoutPage.getCompleteHeader(), CommonConstants.ORDER_SUCCESS_HEADER, "Success header message should match");
        Assert.assertEquals(checkoutPage.getPageTitle(), CommonConstants.CHECKOUT_COMPLETE_TITLE, "Page title should be 'Checkout: Complete!'");
        LogUtil.info("Checkout test passed - order completed successfully");
    }
}
