package project.automation.tests;

import org.testng.annotations.Test;
import project.automation.components.PageIndicator;
import project.automation.core.BaseTest;
import project.automation.pages.HomePage;

@Test(description = "The user selects the button next page and the page successfully loads")
public class NextPageShowsDistinctBooksTest extends BaseTest {
    public void selectNextPage() {
        HomePage.open();
        PageIndicator.NEXT_BUTTON.click();
        PageIndicator.CURRENT_PAGE.verifyTextContains("Page 2");
    }
}
