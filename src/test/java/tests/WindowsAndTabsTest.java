package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

/**
 * TOPIC 8 - Multiple windows and tabs
 *
 * What you learn: getWindowHandle(), getWindowHandles(), switchTo().window(),
 * close(), and Selenium 4 switchTo().newWindow(WindowType.TAB).
 *
 * Practice site: the-internet.herokuapp.com/windows
 */
public class WindowsAndTabsTest extends BaseTest {

    @Test
    public void switchToNewWindow() {
        driver.get(HEROKU + "/windows");
        String original = driver.getWindowHandle();

        driver.findElement(By.linkText("Click Here")).click();
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.numberOfWindowsToBe(2));

        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(original)) {
                driver.switchTo().window(handle);
            }
        }
        Assert.assertEquals(driver.findElement(By.tagName("h3")).getText(), "New Window");

        driver.close();
        driver.switchTo().window(original);
        Assert.assertEquals(driver.findElement(By.tagName("h3")).getText(), "Opening a new window");
    }

    @Test
    public void openNewTabSelenium4() {
        driver.get(SAUCE);
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get(HEROKU);

        Assert.assertEquals(driver.getWindowHandles().size(), 2);
        Assert.assertTrue(driver.getCurrentUrl().contains("herokuapp"));
    }
}