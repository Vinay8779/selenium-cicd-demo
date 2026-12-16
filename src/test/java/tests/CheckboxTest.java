package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

/**
 * TOPIC 6 - Checkboxes (radio buttons work the same way)
 *
 * What you learn: click() + isSelected(), only clicking when needed,
 * looping through a list of elements.
 *
 * Practice site: the-internet.herokuapp.com/checkboxes
 */
public class CheckboxTest extends BaseTest {

    @Test
    public void tickAndUntick() {
        driver.get(HEROKU + "/checkboxes");
        List<WebElement> boxes = driver.findElements(By.cssSelector("input[type='checkbox']"));

        if (!boxes.get(0).isSelected()) {
            boxes.get(0).click();
        }
        Assert.assertTrue(boxes.get(0).isSelected());

        if (boxes.get(1).isSelected()) {
            boxes.get(1).click();
        }
        Assert.assertFalse(boxes.get(1).isSelected());
    }

    @Test
    public void selectAll() {
        driver.get(HEROKU + "/checkboxes");
        for (WebElement box : driver.findElements(By.cssSelector("input[type='checkbox']"))) {
            if (!box.isSelected()) {
                box.click();
            }
            Assert.assertTrue(box.isSelected());
        }
    }
}