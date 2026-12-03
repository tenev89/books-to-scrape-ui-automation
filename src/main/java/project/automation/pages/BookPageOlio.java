package project.automation.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;
import project.automation.core.BasePage;

public class BookPageOlio extends BasePage {
    private static final By PRICE = By.cssSelector(".product_main .price_color");

    /**
     * Assert that the price is expected
     * @param expectedPrice the price that will appear on the selected book page
     * @param messageOnFailure the message that will appear in your reports in case of assert test failure
     */
    @Step("Verify the price is \"{expectedPrice}\"")
    public static void verifyPrice(String expectedPrice, String messageOnFailure) {
        String actualPrice = getText(PRICE);
        Assert.assertEquals(actualPrice, expectedPrice, messageOnFailure);
    }

    /**
     * Assert that the price is prefixed with the expected currency symbol
     * @param expectedCurrencySymbol the currency symbol expected at the start of the price, e.g. "£"
     * @param messageOnFailure the message that will appear in your reports in case of assert test failure
     */
    @Step("Verify the price starts with \"{expectedCurrencySymbol}\"")
    public static void verifyPriceCurrencySymbol(String expectedCurrencySymbol, String messageOnFailure) {
        String actualPrice = getText(PRICE);
        Assert.assertTrue(actualPrice.startsWith(expectedCurrencySymbol), messageOnFailure);
    }
}
