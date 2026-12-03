package project.automation.tests;

import org.testng.annotations.Test;
import project.automation.core.BaseTest;
import project.automation.pages.BookPageSoumission;
import project.automation.pages.HomePage;

@Test(description = "Product information table contains complete data")
public class ProductInformationTest extends BaseTest {
    public void productTableContainsCompleteData() {
        HomePage.open();
        HomePage.clickSoumissionBookLink();
        BookPageSoumission.verifyProductInformation();
    }
}
