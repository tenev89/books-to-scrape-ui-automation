package project.automation.components;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;
import project.automation.core.BasePage;

public class SideBar extends BasePage {
    private static final By SIDE_BAR_CATEGORY_TRAVEL = By.xpath("//div[@class='side_categories']//a[normalize-space(text())='Travel']");
    private static final By SIDE_BAR_CATEGORY_HEADER_TRAVEL = By.xpath("//h1");
    private static final By SIDE_BAR_CATEGORY_FICTION = By.xpath("//div[@class='side_categories']//a[normalize-space(text())='Fiction']");
    private static final By SIDE_BAR_CATEGORY_HEADER_FICTION = By.xpath("//h1");
    private static final By THE_VACATIONERS_BOOK = By.xpath("//a[@title=\"The Vacationers\"]");
    private static final By THE_VACATIONERS_BOOK_TITLE = By.xpath("//h1");
    private static final By BOOKS_BREADCRUMB_LINK = By.xpath("//a[normalize-space(text())=\"Books\"]");

    /**
     * Selecting category "Travel" from the sidebar
     */
    @Step("Open the \"Travel\" category")
    public static void clickTravelCategory() {
        click(SIDE_BAR_CATEGORY_TRAVEL);
    }

    /**
     * Asserts that Travel Header title is expected
     *
     * @param expectedHeaderTitle the expected header title text
     * @param messageOnFailure    the message that will appear in your reports in case of assert test failure
     */
    @Step("Verify the header contains \"{expectedHeaderTitle}\"")
    public static void verifyTravelHeaderTitle(String expectedHeaderTitle, String messageOnFailure) {
        String actualHeaderTitle = getText(SIDE_BAR_CATEGORY_HEADER_TRAVEL);
        Assert.assertTrue(actualHeaderTitle.contains(expectedHeaderTitle), messageOnFailure);
    }

    /**
     * Selecting category "Fiction" from the sidebar
     */
    @Step("Open the \"Fiction\" category")
    public static void clickFictionCategory() {
        click(SIDE_BAR_CATEGORY_FICTION);
    }

    /**
     * Asserts that Fiction Header title is expected
     *
     * @param expectedHeaderTitle the expected header title text
     * @param messageOnFailure    the message that will appear in your reports in case of assert test failure
     */
    @Step("Verify the header contains \"{expectedHeaderTitle}\"")
    public static void verifyFictionHeaderTitle(String expectedHeaderTitle, String messageOnFailure) {
        String actualHeaderTitle = getText(SIDE_BAR_CATEGORY_HEADER_FICTION);
        Assert.assertTrue(actualHeaderTitle.contains(expectedHeaderTitle), messageOnFailure);
    }

    /**
     * Selecting the book "The Vacationers"
     */
    @Step("Open the book \"The Vacationers\"")
    public static void clickTheVacationersBook() {
        scrollToElement(THE_VACATIONERS_BOOK);
        click(THE_VACATIONERS_BOOK);
    }

    /**
     * Asserts that THE VACATIONERS book title is expected
     *
     * @param expectedBookTitle the expected book title text
     * @param messageOnFailure  the message that will appear in your reports in case of assert test failure
     */
    @Step("Verify the book title contains \"{expectedBookTitle}\"")
    public static void verifyTheVacationersBookTitle(String expectedBookTitle, String messageOnFailure) {
        String actualBookTitle = getText(THE_VACATIONERS_BOOK_TITLE);
        Assert.assertTrue(actualBookTitle.contains(expectedBookTitle), messageOnFailure);
    }

    /**
     * Asserts that the Side bar text is expected
     *
     * @param expectedSideBarText the expected sidebar text
     * @param messageOnFailure    the message that will appear in your reports in case of assert test failure
     */
    @Step("Verify the breadcrumb contains \"{expectedSideBarText}\"")
    public static void verifyBooksBreadcrumbText(String expectedSideBarText, String messageOnFailure) {
        String actualSideBarText = getText(BOOKS_BREADCRUMB_LINK);
        Assert.assertTrue(actualSideBarText.contains(expectedSideBarText), messageOnFailure);
    }
}
