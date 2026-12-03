package project.automation.tests;

import org.testng.annotations.Test;
import project.automation.core.BaseTest;
import project.automation.pages.BookPageOlio;
import project.automation.pages.HomePage;

@Test(description = "Price is displayed and correctly formatted for a book on a page")
public class PriceIsDisplayedCorrectlyTest extends BaseTest {
    public void examinePrice() {
        HomePage.open();
        HomePage.clickOlioBookLink();
        BookPageOlio.verifyPrice("£23.88",
                "The price is not displayed correctly");
        BookPageOlio.verifyPriceCurrencySymbol("£",
                "The price is not prefixed with the correct currency symbol");
    }
}
