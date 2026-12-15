package project.automation.tests;

import org.testng.annotations.Test;
import project.automation.core.BaseTest;
import project.automation.pages.BookPage;
import project.automation.pages.HomePage;

@Test(description = "Price is displayed and correctly formatted for a book on a page")
public class PriceIsDisplayedCorrectlyTest extends BaseTest {
    public void examinePrice() {
        HomePage.open();
        HomePage.OLIO_BOOK.click();
        BookPage.PRICE.verifyText("£23.88");
        BookPage.PRICE.verifyTextStartsWith("£");
    }
}
