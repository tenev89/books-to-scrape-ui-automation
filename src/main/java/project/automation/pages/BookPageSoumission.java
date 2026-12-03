package project.automation.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import project.automation.core.BasePage;
import project.automation.utils.Browser;

import java.util.LinkedHashMap;
import java.util.Map;

public class BookPageSoumission extends BasePage {
    private static final By PRODUCT_INFO_ROWS = By.cssSelector("table tr");

    private static final Map<String, String> EXPECTED_PRODUCT_INFO = Map.of(
            "UPC", "6957f44c3847a760",
            "Product Type", "Books",
            "Price (excl. tax)", "£50.10",
            "Price (incl. tax)", "£50.10",
            "Tax", "£0.00",
            "Availability", "In stock (20 available)",
            "Number of reviews", "0");

    /**
     * Asserts that the Product Information table shows the expected fields and values
     */
    @Step("Verify the product information table")
    public static void verifyProductInformation() {
        Assert.assertEquals(getProductInformation(), EXPECTED_PRODUCT_INFO,
                "Product information table is not displayed correctly");
    }

    /**
     * Reads the whole Product Information table
     * @return every field name with its value, e.g. "UPC" -> "6957f44c3847a760"
     */
    private static Map<String, String> getProductInformation() {
        Map<String, String> productInfo = new LinkedHashMap<>();
        for (WebElement row : Browser.driver.findElements(PRODUCT_INFO_ROWS)) {
            String field = row.findElement(By.tagName("th")).getText();
            String value = row.findElement(By.tagName("td")).getText();
            productInfo.put(field, value);
        }
        return productInfo;
    }
}
