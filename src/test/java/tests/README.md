# Selenium Test Topics - Detailed Notes

Each file in this folder teaches one Selenium topic. Study them in order.
Practice sites: [saucedemo.com](https://www.saucedemo.com) and [the-internet.herokuapp.com](https://the-internet.herokuapp.com).

| # | File | Topic |
|---|---|---|
| 0 | [LoginTest](LoginTest.java) | First test |
| 1 | [BrowserCommandsTest](BrowserCommandsTest.java) | Browser commands |
| 2 | [LocatorsTest](LocatorsTest.java) | Locators |
| 3 | [WebElementCommandsTest](WebElementCommandsTest.java) | Element commands |
| 4 | [WaitsTest](WaitsTest.java) | Waits |
| 5 | [DropdownTest](DropdownTest.java) | Dropdowns |
| 6 | [CheckboxTest](CheckboxTest.java) | Checkboxes |
| 7 | [AlertsTest](AlertsTest.java) | JavaScript alerts |
| 8 | [WindowsAndTabsTest](WindowsAndTabsTest.java) | Windows and tabs |

**Run one class:** `mvn clean test -Dtest=ClassName`
**Run one method:** `mvn clean test -Dtest=ClassName#methodName`
**Run without a browser window:** add `-Dheadless=true`

---

## Topic 0 - First test (`LoginTest`)

**What it is:** the simplest complete test. It opens a website, logs in, and checks the result.

**Steps in the test**
1. `@BeforeMethod` opens Chrome.
2. `@Test` logs in with a valid user and checks the URL contains `inventory`.
3. `@AfterMethod` closes the browser.

**Key ideas**
| Item | Meaning |
|---|---|
| `@Test` | Marks a method as a test |
| `@BeforeMethod` / `@AfterMethod` | Run before and after every test |
| `Assert.assertTrue(...)` | The test fails if the condition is false |

**Common mistakes**
- Forgetting `driver.quit()`, which leaves browsers open.
- Class name not ending with `Test`, so Maven skips it.

---

## Topic 1 - Browser commands (`BrowserCommandsTest`)

**What it is:** commands that control the browser window itself, not elements on the page.

| Command | What it does |
|---|---|
| `driver.get(url)` | Opens a page and waits for it to load |
| `getTitle()` | Returns the browser tab title |
| `getCurrentUrl()` | Returns the address in the address bar |
| `getPageSource()` | Returns the page HTML as text |
| `navigate().to(url)` | Opens a page (keeps history) |
| `navigate().back()` / `forward()` / `refresh()` | Same as the browser buttons |
| `manage().window().maximize()` | Maximizes the window |
| `manage().window().setSize(...)` | Sets a custom window size |

**Tests in the file**
- `titleUrlAndSource` checks title, URL and page text.
- `navigationCommands` goes to a second site, then back, forward and refresh.
- `windowCommands` changes the window size.

**Tip:** `get()` and `navigate().to()` do almost the same thing. `navigate()` also gives you back, forward and refresh.

---

## Topic 2 - Locators (`LocatorsTest`)

**What it is:** a locator tells Selenium *which* element on the page to use. Every action (click, type, read) starts with a locator.

| Locator | Example | Best for |
|---|---|---|
| `By.id` | `By.id("user-name")` | First choice, ids are usually unique |
| `By.name` | `By.name("password")` | Form fields |
| `By.className` | `By.className("login_logo")` | One class name only |
| `By.tagName` | `By.tagName("input")` | Finding lists of the same tag |
| `By.linkText` | `By.linkText("Checkboxes")` | Links, exact text |
| `By.partialLinkText` | `By.partialLinkText("Dropd")` | Links, part of the text |
| `By.cssSelector` | `By.cssSelector("input[data-test='username']")` | Flexible and fast |
| `By.xpath` | `By.xpath("//input[@type='password']")` | Complex cases, text matching |
| Relative locator | `with(By.tagName("input")).below(By.id("user-name"))` | Selenium 4: find by position |

**findElement vs findElements**
- `findElement` returns one element and throws `NoSuchElementException` if missing.
- `findElements` returns a list. The list is empty if nothing matches.

**Order of preference:** id, name, CSS, XPath (last resort).

**Common mistakes**
- Using `className` with two classes (`"btn primary"`). Use CSS instead: `.btn.primary`.
- Copying very long absolute XPaths from the browser. They break easily.

---

## Topic 3 - WebElement commands (`WebElementCommandsTest`)

**What it is:** commands you use on an element after you have found it.

| Command | What it does |
|---|---|
| `sendKeys("text")` | Types into a field |
| `clear()` | Empties a field |
| `click()` | Clicks the element |
| `getText()` | Returns the visible text |
| `getAttribute("value")` | Returns an attribute, such as what is typed in a box |
| `getCssValue("color")` | Returns a style value |
| `isDisplayed()` | True if visible |
| `isEnabled()` | True if it can be used |
| `isSelected()` | True if a checkbox or radio is ticked |

**getText vs getAttribute("value")**
- `getText()` reads text shown on the page, such as a message or button label.
- `getAttribute("value")` reads what is inside an input box. `getText()` on a text box returns an empty string.

**Tests in the file**
- `typeAndClear` types, reads back, clears.
- `clickAndGetText` clicks Login with empty fields and reads the error message.
- `displayedEnabledAttributes` checks the state of the Login button.
- `isSelectedOnCheckboxes` checks which boxes start ticked.

---

## Topic 4 - Waits (`WaitsTest`)

**What it is:** pages load parts at different speeds. A wait tells Selenium to pause until something is ready. Missing waits are the number one cause of flaky tests.

| Wait | How it works | Use it when |
|---|---|---|
| Implicit | Set once, applies to every `findElement` | Simple projects only |
| Explicit | `WebDriverWait` waits for one condition | **Best choice** |
| Fluent | Explicit wait with your own polling and ignored errors | Special cases |

**Example (explicit wait)**
```java
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
WebElement finish = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
```

**Common ExpectedConditions**
`visibilityOfElementLocated`, `elementToBeClickable`, `urlContains`, `titleIs`, `alertIsPresent`, `numberOfWindowsToBe`.

**Rules**
- Never use `Thread.sleep()`. It always waits the full time, even when the page is ready.
- Do not mix implicit and explicit waits. It can cause confusing delays.

**Tests in the file:** `implicitWait`, `explicitWait`, `fluentWait`, `otherExpectedConditions`.

---

## Topic 5 - Dropdowns (`DropdownTest`)

**What it is:** the `Select` class controls HTML `<select>` dropdown menus.

```html
<select id="dropdown">
  <option value="">Please select an option</option>
  <option value="1">Option 1</option>
  <option value="2">Option 2</option>
</select>
```

| Method | Chooses by |
|---|---|
| `selectByVisibleText("Option 1")` | The text you see (most readable) |
| `selectByValue("2")` | The `value` attribute |
| `selectByIndex(1)` | Position, starting from 0 (least stable) |
| `getFirstSelectedOption()` | Returns the chosen option |
| `getOptions()` | Returns all options as a list |
| `isMultiple()` | True if several options can be chosen |

**Limit:** `Select` works only on real `<select>` tags. Custom dropdowns built from `<div>` or `<ul>` need a normal click on the dropdown, then a click on the option.

**Tests in the file:** `selectOptions` (all three ways to choose) and `readOptions` (count and type).

---

## Topic 6 - Checkboxes (`CheckboxTest`)

**What it is:** ticking and unticking checkboxes. Radio buttons use the same commands.

| Command | What it does |
|---|---|
| `click()` | Toggles the checkbox (tick becomes untick, untick becomes tick) |
| `isSelected()` | True if the box is ticked |
| `findElements(...)` | Returns every checkbox as a list, so you can loop through them |

**Safe pattern:** check the state first, then click only when needed.
```java
if (!box.isSelected()) {
    box.click();
}
```

**Tests in the file:** `tickAndUntick` (set two boxes to a known state) and `selectAll` (loop through all boxes).

**Radio buttons:** same code. A radio can't be unticked by clicking it again. Click a different one instead.

---

## Topic 7 - JavaScript alerts (`AlertsTest`)

**What it is:** browsers show three kinds of pop-up boxes. Selenium must switch to the alert before it can read or close it.

| Type | What the user sees | What you do |
|---|---|---|
| Alert | Message with OK | `accept()` |
| Confirm | Message with OK and Cancel | `accept()` for OK, `dismiss()` for Cancel |
| Prompt | Message with a text box | `sendKeys("text")` then `accept()` |

| Command | What it does |
|---|---|
| `switchTo().alert()` | Moves focus to the alert |
| `getText()` | Reads the message |
| `accept()` / `dismiss()` | Clicks OK / Cancel |
| `sendKeys("text")` | Types into a prompt |
| `ExpectedConditions.alertIsPresent()` | Waits until the alert appears |

**Rules**
- Wait for the alert first, or you get `NoAlertPresentException`.
- While an alert is open, other Selenium commands fail until you accept or dismiss it.
- HTML pop-ups (styled modal boxes) are normal elements, not alerts.

**Tests in the file:** `simpleAlert`, `confirmAlertDismiss`, `promptAlert`.

---

## Topic 8 - Windows and tabs (`WindowsAndTabsTest`)

**What it is:** links can open a new window or tab. Selenium controls only one window at a time, so you must switch to the new one before using it.

Every window has a unique ID called a **handle**.

| Command | What it does |
|---|---|
| `getWindowHandle()` | ID of the current window |
| `getWindowHandles()` | IDs of all open windows |
| `switchTo().window(id)` | Moves Selenium to that window |
| `close()` | Closes only the current window |
| `quit()` | Closes all windows and ends the session |
| `switchTo().newWindow(WindowType.TAB)` | Selenium 4: opens and switches to a new tab |

**Pattern**
1. Save the original handle.
2. Click the link that opens the new window.
3. Wait with `numberOfWindowsToBe(2)`.
4. Loop through `getWindowHandles()` and switch to the one that is not the original.
5. After `close()`, switch back to the original.

**Common mistakes**
- Not switching back after `close()` causes `NoSuchWindowException`.
- Not waiting for the new window to open.

**Tests in the file:** `switchToNewWindow` and `openNewTabSelenium4`.

---


*More topics are added here as each one is completed.*
