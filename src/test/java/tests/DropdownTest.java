package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

/**
 * TOPIC 5 - Dropdowns
 *
 * What you learn: the Select class - selectByVisibleText, selectByValue,
 * selectByIndex, getFirstSelectedOption, getOptions.
 *
 * Practice site: the-internet.herokuapp.com/dropdown
 */
public class DropdownTest extends BaseTest {

    @Test
    public void selectOptions() {
        driver.get(HEROKU + "/dropdown");
        Select dropdown = new Select(driver.findElement(By.id("dropdown")));

        dropdown.selectByVisibleText("Option 1");
        Assert.assertEquals(dropdown.getFirstSelectedOption().getText(), "Option 1");

        dropdown.selectByValue("2");
        Assert.assertEquals(dropdown.getFirstSelectedOption().getText(), "Option 2");

        dropdown.selectByIndex(1);
        Assert.assertEquals(dropdown.getFirstSelectedOption().getText(), "Option 1");
    }

    @Test
    public void readOptions() {
        driver.get(HEROKU + "/dropdown");
        Select dropdown = new Select(driver.findElement(By.id("dropdown")));

        Assert.assertEquals(dropdown.getOptions().size(), 3);
        Assert.assertFalse(dropdown.isMultiple());
    }
}