package project.automation.tests;

import org.testng.annotations.Test;
import project.automation.components.SideBar;
import project.automation.core.BaseTest;
import project.automation.pages.HomePage;

@Test(description = "Category navigation filters correctly")
public class SideBarCategoriesFiltersTest extends BaseTest {
    public void filter() {
        HomePage.open();
        SideBar.clickTravelCategory();
        SideBar.verifyTravelHeaderTitle("Travel",
                "Travel category did not open: the header does not contain 'Travel'");
    }
}
