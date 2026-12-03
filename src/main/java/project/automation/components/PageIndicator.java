package project.automation.components;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;
import project.automation.core.BasePage;
import project.automation.pages.HomePage;

public class PageIndicator extends BasePage {

    private static final By NEXT_PAGE_BUTTON = By.cssSelector(".pager .next > a");
    private static final By CURRENT_PAGE_TEXT = By.cssSelector(".pager .current");

    /**
     * Selects the button Next and redirects to second page
     */
    @Step("Click the \"next\" button")
    public static void clickNextPageButton() {
        scrollToElement(NEXT_PAGE_BUTTON);
        click(NEXT_PAGE_BUTTON);
    }

    /**
     * Assert the page number is expected
     * @param expectedPageIndicator the expected page number text, e.g. "Page 2"
     * @param messageOnFailure the message that will appear in your reports in case of assert test failure
     */
    @Step("Verify the pager shows \"{expectedPageIndicator}\"")
    public static void verifyPageIndicator(String expectedPageIndicator, String messageOnFailure) {
        String actualPageIndicator = getText(CURRENT_PAGE_TEXT);
        Assert.assertTrue(actualPageIndicator.contains(expectedPageIndicator), messageOnFailure);
    }

    /**
     * Redirects to the last page
     */
    @Step("Open the last catalogue page")
    public static void openLastPage() {
        int totalPages = PageIndicator.getTotalPageCount();
        HomePage.openPage(totalPages);
    }

    /**
     * Reads the pagination text (e.g. "Page 1 of 50") and returns the total number of pages
     */
    public static int getTotalPageCount() {
        String pageText = getText(CURRENT_PAGE_TEXT).trim();
        String[] words = pageText.split("\\s+");
        return Integer.parseInt(words[words.length - 1]);
    }

    /**
     * Assert that the Next button is not displayed
     * @param messageOnFailure the message that will appear in your reports in case of assert test failure
     */
    @Step("Verify the \"next\" button is not shown")
    public static void verifyNextButtonAbsent(String messageOnFailure) {
        scrollToElement(CURRENT_PAGE_TEXT);
        Assert.assertFalse(isElementPresent(NEXT_PAGE_BUTTON), messageOnFailure);
    }
}
