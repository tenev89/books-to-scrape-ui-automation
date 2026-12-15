package project.automation.tests;

import org.testng.annotations.Test;
import project.automation.core.BaseTest;
import project.automation.pages.BookPage;
import project.automation.pages.HomePage;

import java.util.Map;

@Test(description = "Product information table contains complete data")
public class ProductInformationTest extends BaseTest {
    private static final Map<String, String> SOUMISSION_PRODUCT_INFO = Map.of(
            "UPC", "6957f44c3847a760",
            "Product Type", "Books",
            "Price (excl. tax)", "£50.10",
            "Price (incl. tax)", "£50.10",
            "Tax", "£0.00",
            "Availability", "In stock (20 available)",
            "Number of reviews", "0");

    public void productTableContainsCompleteData() {
        HomePage.open();
        HomePage.SOUMISSION_BOOK.click();
        BookPage.PRODUCT_INFORMATION.verifyRows(SOUMISSION_PRODUCT_INFO);
    }
}
