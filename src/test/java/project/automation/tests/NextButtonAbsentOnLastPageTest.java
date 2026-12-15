package project.automation.tests;

import org.testng.annotations.Test;
import project.automation.components.PageIndicator;
import project.automation.core.BaseTest;
import project.automation.pages.HomePage;

@Test(description = "The Next button is not present on the final pagination page")
public class NextButtonAbsentOnLastPageTest extends BaseTest {
    public void nextButtonAbsentOnLastPage() {
        HomePage.open();
        PageIndicator.openLastPage();
        PageIndicator.CURRENT_PAGE.scrollTo();
        PageIndicator.NEXT_BUTTON.verifyAbsent();
    }
}
