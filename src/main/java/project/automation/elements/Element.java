package project.automation.elements;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import project.automation.utils.Browser;

/**
 * Any element on a page: the actions and the checks that all elements share.
 * It is looked up again on every call, so one instance can be reused across tests and browsers.
 */
public class Element {
    private static final Logger LOG = LoggerFactory.getLogger(Element.class);

    protected final String name;
    protected final By locator;

    /**
     * @param name    the readable name shown in the logs, the report and the failure messages
     * @param locator the locator of the element
     */
    public Element(String name, By locator) {
        this.name = name;
        this.locator = locator;
    }

    /**
     * Finds the element on the current page
     */
    protected WebElement find() {
        return Browser.driver.findElement(locator);
    }

    /**
     * Scrolls the page until the element is in view
     */
    public void scrollTo() {
        LOG.info("Scrolling to {} ({})", name, locator);
        new Actions(Browser.driver).moveToElement(find()).perform();
    }

    /**
     * Scrolls to the element and clicks on it
     */
    @Step("Click {this.name}")
    public void click() {
        scrollTo();
        LOG.info("Clicking {} ({})", name, locator);
        find().click();
    }

    /**
     * Returns the visible text of the element
     */
    public String getText() {
        LOG.info("Reading the text of {} ({})", name, locator);
        return find().getText();
    }

    /**
     * Checks whether the element exists on the page
     */
    public boolean isPresent() {
        return !Browser.driver.findElements(locator).isEmpty();
    }

    /**
     * Asserts that the text of the element is exactly the expected one
     */
    @Step("Verify {this.name} is \"{expectedText}\"")
    public void verifyText(String expectedText) {
        Assert.assertEquals(getText(), expectedText, name + " has the wrong text");
    }

    /**
     * Asserts that the text of the element contains the expected one
     */
    @Step("Verify {this.name} contains \"{expectedText}\"")
    public void verifyTextContains(String expectedText) {
        String actualText = getText();
        Assert.assertTrue(actualText.contains(expectedText),
                String.format("%s should contain \"%s\" but was \"%s\"", name, expectedText, actualText));
    }

    /**
     * Asserts that the text of the element starts with the expected one
     */
    @Step("Verify {this.name} starts with \"{expectedPrefix}\"")
    public void verifyTextStartsWith(String expectedPrefix) {
        String actualText = getText();
        Assert.assertTrue(actualText.startsWith(expectedPrefix),
                String.format("%s should start with \"%s\" but was \"%s\"", name, expectedPrefix, actualText));
    }

    /**
     * Asserts that the element does not exist on the page
     */
    @Step("Verify {this.name} is not shown")
    public void verifyAbsent() {
        Assert.assertFalse(isPresent(), name + " should not be on the page but it is");
    }
}
