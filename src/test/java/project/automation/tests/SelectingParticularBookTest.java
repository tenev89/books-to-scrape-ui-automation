package project.automation.tests;

import org.testng.annotations.Test;
import project.automation.components.SideBar;
import project.automation.core.BaseTest;
import project.automation.pages.HomePage;

@Test(description = "The user selects a book from the side bar category list")
public class SelectingParticularBookTest extends BaseTest {
    public void selectBook() {
        HomePage.open();
        SideBar.clickFictionCategory();
        SideBar.verifyFictionHeaderTitle("Fiction",
                "Fiction category did not open: the header does not contain 'Fiction'");
        SideBar.clickTheVacationersBook();
        SideBar.verifyTheVacationersBookTitle("The Vacationers",
                "Book page did not open: the title does not contain 'The Vacationers'");
    }
}
