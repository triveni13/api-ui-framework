package com.frontendTest;

import com.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.InteractionUtil;

import java.util.List;

public class youtube extends BaseTest {

    private static final String TEXT = "songs";
    private static final int REQUIRED_RESULT_COUNT = 50;

    @Test
    public void openYouTube() {

//        1. open you tube
//        2. Click Search Button
//        3. assert that the Value should be present in first 50
//        4. The test should pass when all 50 should match .. else fail.

        getDriver().get("https://youtube.com/");
        getDriver().findElement(By.id("Search Button")).click();
        getDriver().findElement(By.id("SearchTab")).sendKeys(TEXT);

        List<WebElement> elements = InteractionUtil.findElements(getDriver(), "AllValues");
        int size = elements == null ? 0 : elements.size();
        if (size == 0) {
            throw new IllegalStateException("Expected elements for 'AllValues' but list was null or empty");
        }
        if (size < REQUIRED_RESULT_COUNT) {
            throw new IllegalStateException(
                    "Expected at least " + REQUIRED_RESULT_COUNT + " elements for 'AllValues' but found " + size);
        }

        for (int i = 0; i < REQUIRED_RESULT_COUNT; i++) {
            Assert.assertTrue(elements.get(i).getText().contains(TEXT), "test failed ");

        }
    }
}
