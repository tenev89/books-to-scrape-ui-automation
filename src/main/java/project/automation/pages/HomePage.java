package project.automation.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;
import project.automation.core.BasePage;
import project.automation.utils.Browser;

public class HomePage extends BasePage {
    private static final String HOME_PAGE_URL = "https://books.toscrape.com/";
    private static final String CATALOG_PAGE_URL = "https://books.toscrape.com/catalogue/page-%d.html";
    private static final By BOOK_OLIO = By.cssSelector("a[title=\"Olio\"]");
    private static final By BOOK_SOUMISSION = By.cssSelector("a[title=\"Soumission\"]");

    /**
     * Opens the Home Page of books.toscrape.com
     */
    @Step("Open the home page")
    public static void open() {
        Browser.driver.get(HOME_PAGE_URL);
    }

    /**
     * Navigates directly to a given listing page number
     *
     * @param pageNumber the page number to open
     */
    @Step("Open catalogue page {pageNumber}")
    public static void openPage(int pageNumber) {
        Browser.driver.get(String.format(CATALOG_PAGE_URL, pageNumber));
    }

    /**
     * Asserts that Page title is expected
     *
     * @param expectedTitle    the expected title page message
     * @param messageOnFailure the message that will appear in your reports in case of assert test failure
     */
    @Step("Verify the page title contains \"{expectedTitle}\"")
    public static void verifyPageTitle(String expectedTitle, String messageOnFailure) {
        String actualTitle = Browser.driver.getTitle();
        Assert.assertTrue(actualTitle.contains(expectedTitle), messageOnFailure);
    }

    /**
     * Opens the "Olio" book page
     */
    @Step("Open the book \"Olio\"")
    public static void clickOlioBookLink() {
        scrollToElement(BOOK_OLIO);
        click(BOOK_OLIO);
    }

    /**
     * Opens the "Soumission" book page
     */
    @Step("Open the book \"Soumission\"")
    public static void clickSoumissionBookLink() {
        click(BOOK_SOUMISSION);
    }
}
