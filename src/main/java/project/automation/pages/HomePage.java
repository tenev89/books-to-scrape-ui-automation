package project.automation.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import project.automation.elements.Element;
import project.automation.utils.Browser;

public class HomePage {
    private static final String HOME_PAGE_URL = "https://books.toscrape.com/";
    private static final String CATALOG_PAGE_URL = "https://books.toscrape.com/catalogue/page-%d.html";

    public static final Element OLIO_BOOK = new Element("\"Olio\" book", By.cssSelector("h3 a[title=\"Olio\"]"));
    public static final Element SOUMISSION_BOOK = new Element("\"Soumission\" book", By.cssSelector("h3 a[title=\"Soumission\"]"));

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
     * Returns the title of the browser tab
     */
    @Step("Read the page title")
    public static String getPageTitle() {
        return Browser.driver.getTitle();
    }
}
