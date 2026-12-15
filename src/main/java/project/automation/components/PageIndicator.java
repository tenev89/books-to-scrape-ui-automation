package project.automation.components;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import project.automation.elements.Element;
import project.automation.pages.HomePage;

/**
 * The pagination under the list of books
 */
public class PageIndicator {
    public static final Element NEXT_BUTTON = new Element("\"next\" button", By.cssSelector(".pager .next > a"));
    public static final Element CURRENT_PAGE = new Element("Current page text", By.cssSelector(".pager .current"));

    /**
     * Redirects to the last page
     */
    @Step("Open the last catalogue page")
    public static void openLastPage() {
        HomePage.openPage(getTotalPageCount());
    }

    /**
     * Reads the pagination text (e.g. "Page 1 of 50") and returns the total number of pages
     */
    public static int getTotalPageCount() {
        String[] words = CURRENT_PAGE.getText().trim().split("\\s+");
        return Integer.parseInt(words[words.length - 1]);
    }
}
