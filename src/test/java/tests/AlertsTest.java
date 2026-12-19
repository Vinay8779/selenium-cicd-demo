package tests;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

/**
 * TOPIC 7 - JavaScript alerts
 *
 * What you learn: switchTo().alert(), accept(), dismiss(), getText(),
 * sendKeys() on a prompt, waiting with alertIsPresent().
 *
 * Practice site: the-internet.herokuapp.com/javascript_alerts
 */
public class AlertsTest extends BaseTest {

    private Alert waitForAlert() {
        return new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.alertIsPresent());
    }

    private String result() {
        return driver.findElement(By.id("result")).getText();
    }

    @Test
    public void simpleAlert() {
        driver.get(HEROKU + "/javascript_alerts");
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

        Alert alert = waitForAlert();
        Assert.assertEquals(alert.getText(), "I am a JS Alert");
        alert.accept();
        Assert.assertEquals(result(), "You successfully clicked an alert");
    }

    @Test
    public void confirmAlertDismiss() {
        driver.get(HEROKU + "/javascript_alerts");
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

        waitForAlert().dismiss();
        Assert.assertEquals(result(), "You clicked: Cancel");
    }

    @Test
    public void promptAlert() {
        driver.get(HEROKU + "/javascript_alerts");
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

        Alert alert = waitForAlert();
        alert.sendKeys("Selenium");
        alert.accept();
        Assert.assertEquals(result(), "You entered: Selenium");
    }
}