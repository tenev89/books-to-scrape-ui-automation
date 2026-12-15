package project.automation.tests;

import org.testng.annotations.Test;
import project.automation.components.SideBar;
import project.automation.core.BaseTest;
import project.automation.pages.BookPage;
import project.automation.pages.CategoryPage;
import project.automation.pages.HomePage;

@Test(description = "The user selects a book from the side bar category list")
public class SelectingParticularBookTest extends BaseTest {
    public void selectBook() {
        HomePage.open();
        SideBar.FICTION_CATEGORY.click();
        CategoryPage.HEADER.verifyTextContains("Fiction");
        CategoryPage.THE_VACATIONERS_BOOK.click();
        BookPage.TITLE.verifyTextContains("The Vacationers");
    }
}
