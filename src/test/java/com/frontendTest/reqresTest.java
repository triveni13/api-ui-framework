package com.frontendTest;


//Navigate to  https://reqres.in/
//Click on get started
//Wait for that popup to come
//Then close it
//Then click on live demo
//        Then validate the current URL


import com.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.InteractionUtil;

import java.util.Set;

public class reqresTest extends BaseTest {


    @Test
    public void firstTest() {
        getDriver().get("https://reqres.in/");
        getDriver().findElement(By.xpath("//div[@class=\"hidden sm:flex items-center justify-between\"]//a[@data-visitors-event=\"Signup CTA\"]")).click();
        InteractionUtil.waitForElementDisplayed(getDriver(), "//div[@class=\"cl-card cl-signUp-start \uD83D\uDD12\uFE0F cl-internal-d5pd3d\"]", 5);
        getDriver().findElement(By.xpath("//button[@class=\"cl-modalCloseButton cl-button \uD83D\uDD12\uFE0F cl-internal-m12nw6\"]")).click();
        getDriver().findElement(By.xpath("//div[@class=\"rounded-2xl border border-[var(--color-border-default)] bg-[var(--color-bg-alt)] p-5 space-y-3\"][2]/div[3]/a[1]")).click();
        Set<String> windows = getDriver().getWindowHandles();
        getDriver().switchTo().window(windows.stream().toList().get(1));
        Assert.assertEquals(getDriver().getCurrentUrl(),"https://reqres-waitlist-demo.reqres.workers.dev/");
    }
}
