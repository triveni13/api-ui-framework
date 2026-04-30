package utils;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class InteractionUtil {

    private static final int DEFAULT_TIMEOUT = 5;

    private static WebDriverWait newWait(WebDriver driver, int timeoutSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    private static void logFailure(String action, Object target, Throwable t) {
        String detail = t.getMessage() != null ? t.getMessage() : t.getClass().getSimpleName();
        LogUtil.warn(action + " [" + target + "]: " + t.getClass().getSimpleName() + " - " + detail);
    }

    public static WebElement findVisibleElement(WebDriver driver, By locator) {
        try {
            return newWait(driver, DEFAULT_TIMEOUT).until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            logFailure("findVisibleElement", locator, e);
            throw new RuntimeException("Element not visible within timeout: " + locator, e);
        } catch (Exception e) {
            logFailure("findVisibleElement", locator, e);
            throw new RuntimeException("findVisibleElement failed: " + locator, e);
        }
    }

    public static WebElement findVisibleElement(WebDriver driver, String xpath) {
        return findVisibleElement(driver, By.xpath(xpath));
    }

    public static WebElement findElement(WebDriver driver, By locator) {
        try {
            return newWait(driver, DEFAULT_TIMEOUT).until(ExpectedConditions.presenceOfElementLocated(locator));
        } catch (TimeoutException e) {
            logFailure("findElement", locator, e);
            throw new RuntimeException("Element not present within timeout: " + locator, e);
        } catch (Exception e) {
            logFailure("findElement", locator, e);
            throw new RuntimeException("findElement failed: " + locator, e);
        }
    }

    public static WebElement findElement(WebDriver driver, String xpath) {
        return findElement(driver, By.xpath(xpath));
    }

    public static WebElement findClickableElement(WebDriver driver, By locator) {
        try {
            return newWait(driver, DEFAULT_TIMEOUT).until(ExpectedConditions.elementToBeClickable(locator));
        } catch (TimeoutException e) {
            logFailure("findClickableElement", locator, e);
            throw new RuntimeException("Element not clickable within timeout: " + locator, e);
        } catch (Exception e) {
            logFailure("findClickableElement", locator, e);
            throw new RuntimeException("findClickableElement failed: " + locator, e);
        }
    }

    public static WebElement findClickableElement(WebDriver driver, String xpath) {
        return findClickableElement(driver, By.xpath(xpath));
    }

    public static List<WebElement> findElements(WebDriver driver, By locator) {
        try {
            newWait(driver, DEFAULT_TIMEOUT).until(ExpectedConditions.presenceOfElementLocated(locator));
            List<WebElement> elements = driver.findElements(locator);
            if (elements.isEmpty()) {
                IllegalStateException ex = new IllegalStateException("No elements matched locator after wait: " + locator);
                logFailure("findElements", locator, ex);
                throw ex;
            }
            return elements;
        } catch (IllegalStateException e) {
            throw e;
        } catch (Exception e) {
            logFailure("findElements", locator, e);
            throw new RuntimeException("findElements failed: " + locator, e);
        }
    }

    public static List<WebElement> findElements(WebDriver driver, String xpath) {
        return findElements(driver, By.xpath(xpath));
    }

    /**
     * All current matches for {@code locator} with no wait (list may be empty).
     */
    public static List<WebElement> findAllElementsNow(WebDriver driver, By locator) {
        try {
            return driver.findElements(locator);
        } catch (Exception e) {
            logFailure("findAllElementsNow", locator, e);
            throw new RuntimeException("findAllElementsNow failed: " + locator, e);
        }
    }

    public static String getText(WebDriver driver, By locator) {
        try {
            return findElement(driver, locator).getText().trim();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            logFailure("getText", locator, e);
            throw new RuntimeException("getText failed: " + locator, e);
        }
    }

    public static String getText(WebDriver driver, String xpath) {
        return getText(driver, By.xpath(xpath));
    }

    public static void sendText(WebDriver driver, By locator, String text) {
        try {
            WebElement element = findElement(driver, locator);
            element.clear();
            element.sendKeys(text);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
            logFailure("sendText", locator, e);
            throw new RuntimeException("sendText failed: " + locator, e);
        }
    }

    public static void sendText(WebDriver driver, String xpath, String text) {
        sendText(driver, By.xpath(xpath), text);
    }

    public static boolean clickElement(WebDriver driver, By locator) {
        try {
            WebElement element = newWait(driver, DEFAULT_TIMEOUT).until(ExpectedConditions.elementToBeClickable(locator));
            element.click();
            return true;
        } catch (Exception e) {
            logFailure("clickElement", locator, e);
            return false;
        }
    }

    public static boolean clickElement(WebDriver driver, String xpath) {
        return clickElement(driver, By.xpath(xpath));
    }

    /**
     * Clicks after waiting for clickability; throws if the click does not complete successfully.
     */
    public static void click(WebDriver driver, By locator) {
        if (!clickElement(driver, locator)) {
            throw new RuntimeException("Failed to click element: " + locator);
        }
    }

    public static void click(WebDriver driver, String xpath) {
        click(driver, By.xpath(xpath));
    }

    public static boolean isElementDisplayed(WebDriver driver, By locator) {
        try {
            WebElement element = newWait(driver, DEFAULT_TIMEOUT)
                    .until(ExpectedConditions.presenceOfElementLocated(locator));
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isElementDisplayed(WebDriver driver, String xpath) {
        return isElementDisplayed(driver, By.xpath(xpath));
    }

    public static boolean hoverOverElement(WebDriver driver, By locator) {
        try {
            Actions actions = new Actions(driver);
            WebElement element = findElement(driver, locator);
            actions.moveToElement(element).perform();
            return true;
        } catch (Exception e) {
            logFailure("hoverOverElement", locator, e);
            return false;
        }
    }

    public static boolean hoverOverElement(WebDriver driver, String xpath) {
        return hoverOverElement(driver, By.xpath(xpath));
    }

    public static boolean waitForElementDisplayed(WebDriver driver, By locator, int timeout) {
        try {
            newWait(driver, timeout).until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            logFailure("waitForElementDisplayed", locator, e);
            return false;
        } catch (Exception e) {
            logFailure("waitForElementDisplayed", locator, e);
            return false;
        }
    }

    public static boolean waitForElementDisplayed(WebDriver driver, String xpath, int timeout) {
        return waitForElementDisplayed(driver, By.xpath(xpath), timeout);
    }

    public static boolean waitForUrlContains(WebDriver driver, String urlFragment, int timeoutSeconds) {
        try {
            newWait(driver, timeoutSeconds).until(ExpectedConditions.urlContains(urlFragment));
            return true;
        } catch (TimeoutException e) {
            logFailure("waitForUrlContains", urlFragment, e);
            return false;
        } catch (Exception e) {
            logFailure("waitForUrlContains", urlFragment, e);
            return false;
        }
    }

    public static boolean scrollToElement(WebDriver driver, By locator) {
        try {
            WebElement element = newWait(driver, DEFAULT_TIMEOUT).until(ExpectedConditions.visibilityOfElementLocated(locator));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});", element);
            return true;
        } catch (Exception e) {
            logFailure("scrollToElement", locator, e);
            return false;
        }
    }

    public static boolean scrollToElement(WebDriver driver, String xpath) {
        return scrollToElement(driver, By.xpath(xpath));
    }

    public static boolean scrollToBottom(WebDriver driver) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
            return true;
        } catch (Exception e) {
            logFailure("scrollToBottom", "page", e);
            return false;
        }
    }

    public static boolean scrollToTop(WebDriver driver) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollTo(0, 0)");
            return true;
        } catch (Exception e) {
            logFailure("scrollToTop", "page", e);
            return false;
        }
    }
}
