package project.automation.core;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import project.automation.utils.Browser;

public class BasePage {
    private static final Logger LOG = LoggerFactory.getLogger(BasePage.class);

    /**
     * Clicks on the element
     *
     * @param locator the locator of the element
     */
    protected static void click(By locator) {
        LOG.info("Clicking {}", locator);
        Browser.driver.findElement(locator).click();
    }

    /**
     * Returns the visible text of the element
     *
     * @param locator the locator of the element
     * @return the text of the element
     */
    protected static String getText(By locator) {
        LOG.info("Reading the text of {}", locator);
        return Browser.driver.findElement(locator).getText();
    }

    /**
     * Scrolls the page until the element is in view
     *
     * @param locator the locator of the element
     */
    protected static void scrollToElement(By locator) {
        LOG.info("Scrolling to {}", locator);
        Actions actions = new Actions(Browser.driver);
        actions.moveToElement(Browser.driver.findElement(locator)).perform();
    }

    /**
     * Checks whether the element exists on the page
     *
     * @param locator the locator of the element
     * @return true if the element is found, false otherwise
     */
    protected static boolean isElementPresent(By locator) {
        return !Browser.driver.findElements(locator).isEmpty();
    }
}
